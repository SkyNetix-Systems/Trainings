import {Client, ID, type Models, Query, TablesDB} from 'appwrite';

// Appwrite configuration
const ENDPOINT = import.meta.env.VITE_APPWRITE_ENDPOINT;
const PROJECT_ID = import.meta.env.VITE_APPWRITE_PROJECT_ID;
const DATABASE_ID = import.meta.env.VITE_APPWRITE_DATABASE_ID;
const TABLE_ID = import.meta.env.VITE_APPWRITE_TABLE_ID;

if (!ENDPOINT || !PROJECT_ID || !DATABASE_ID || !TABLE_ID) {
    throw new Error('Missing Appwrite environment variables');
}

// Initialize Appwrite client
const client = new Client()
    .setEndpoint(ENDPOINT)
    .setProject(PROJECT_ID);

const tablesDB = new TablesDB(client);

// Movie interface
interface Movie {
    id: number;
    poster_path: string | null;
}

// Matches Appwrite METRICS columns: SEARCH_TERM, COUNT, MOVIE_ID, POSTER_URL
export interface TrendingMovie extends Models.Row {
    SEARCH_TERM: string;
    COUNT: number;
    MOVIE_ID: number;
    POSTER_URL: string;
}

const normalizeSearchTerm = (term: string) => term.trim().toLowerCase();

const buildPosterUrl = (posterPath: string | null) =>
    posterPath
        ? `https://image.tmdb.org/t/p/w500${posterPath}`
        : 'https://placehold.co/500x750?text=No+Poster';

// Update search count
export const updateSearchCount = async (
    searchTerm: string,
    movie: Movie
): Promise<void> => {
    const normalizedTerm = normalizeSearchTerm(searchTerm);
    if (!normalizedTerm) return;

    try {
        const result = await tablesDB.listRows<TrendingMovie>({
            databaseId: DATABASE_ID,
            tableId: TABLE_ID,
            queries: [
                Query.equal('SEARCH_TERM', normalizedTerm),
            ],
        });

        if (result.rows.length > 0) {
            const row = result.rows[0];

            await tablesDB.updateRow({
                databaseId: DATABASE_ID,
                tableId: TABLE_ID,
                rowId: row.$id,
                data: {
                    COUNT: row.COUNT + 1,
                },
            });
        } else {
            await tablesDB.createRow({
                databaseId: DATABASE_ID,
                tableId: TABLE_ID,
                rowId: ID.unique(),
                data: {
                    SEARCH_TERM: normalizedTerm,
                    COUNT: 1,
                    MOVIE_ID: movie.id,
                    POSTER_URL: buildPosterUrl(movie.poster_path),
                },
            });
        }
    } catch (error: unknown) {
        console.error('Error updating search count:', error);
    }
};

// Get trending movies
export const getTrendingMovies = async (): Promise<TrendingMovie[]> => {
    try {
        const result = await tablesDB.listRows<TrendingMovie>({
            databaseId: DATABASE_ID,
            tableId: TABLE_ID,
            queries: [
                Query.limit(5),
                Query.orderDesc('COUNT'),
            ],
        });

        return result.rows;
    } catch (error: unknown) {
        console.error('Error fetching trending movies:', error);
        return [];
    }
};