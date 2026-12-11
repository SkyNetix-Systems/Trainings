import { useState } from 'react';
import axios from 'axios';

export default function App() {
  const [message, setMessage] = useState('');
  const [error, setError] = useState('');
  const [loading, setLoading] = useState(false);

  async function getMessage() {
    setLoading(true);
    setError('');
    setMessage('');

    try {
      const response = await axios.get('http://localhost:8080/api/hello');
      setMessage(response.data);
    } catch (err) {
      setError('Could not connect to Spring Boot. Make sure the backend is running on port 8080.');
    } finally {
      setLoading(false);
    }
  }

  return (
    <main className="container">
      <section className="panel">
        <p className="eyebrow">SKYNETIX • MINI PROJECT</p>
        <h1>React + Spring Boot</h1>
        <p className="intro">
          Click the button to call a Spring Boot REST API and display its response here.
        </p>

        <button onClick={getMessage} disabled={loading}>
          {loading ? 'Calling backend...' : 'Get Backend Message'}
        </button>

        {message && <div className="result success">{message}</div>}
        {error && <div className="result error">{error}</div>}

        <p className="endpoint">GET http://localhost:8080/api/hello</p>
      </section>
    </main>
  );
}
