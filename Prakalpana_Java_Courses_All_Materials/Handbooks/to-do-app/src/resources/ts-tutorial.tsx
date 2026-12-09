import React, { useState } from "react";

/**
 * SkyNetix Systems — TypeScript Student Tutorial
 * Based on the supplied 10-page TypeScript Handbook PDF.
 * Save as src/ts-tutorial.tsx in a React + TypeScript project and render
 * <TypeScriptTutorial /> from App.tsx.
 * Code snippets are displayed for learning; they are not executed here.
 */

type Lesson = {
  id: string;
  title: string;
  concept: string;
  why: string;
  code: string;
  explanation: string[];
  exercise: string;
};

const lessons: Lesson[] = [
  {
    id: "overview",
    title: "1. TypeScript overview and setup",
    concept: "TypeScript is JavaScript with a static type system. The compiler checks many mistakes before the program runs and compiles TypeScript into JavaScript. Browsers execute JavaScript, not TypeScript source directly.",
    why: "Types document the intended shape of data and help editors provide safer autocomplete. Remember that TypeScript types do not validate untrusted data at runtime.",
    code: `# Create a project\nmkdir ts-handbook-demo\ncd ts-handbook-demo\nnpm init -y\nnpm install -D typescript\nnpx tsc --init\n\n# Compile and run one file\nnpx tsc src.ts\nnode src.js\n\n// src.ts\nconst courseName: string = "TypeScript Basics";\nconsole.log(\`Welcome to \${courseName}\`);`,
    explanation: ["npm init -y creates package.json with default settings.", "npm install -D typescript installs TypeScript as a development dependency.", "npx tsc --init creates tsconfig.json, which controls compiler behavior.", "npx tsc src.ts compiles the file; Node can run the generated JavaScript.", "For browser applications, a bundler such as Vite is commonly used."],
    exercise: "Create number, string and boolean variables. Compile the file, then deliberately assign a string to the number variable and read the compiler error."
  },
  {
    id: "primitive-types",
    title: "2. Primitive types, inference and annotations",
    concept: "Common primitive types are string, number, boolean, bigint, symbol, null and undefined. An annotation explicitly states a type. Type inference means TypeScript determines a type from the initial value.",
    why: "You do not need to annotate every variable. Prefer const when a binding will not be reassigned and let when it will. const does not deeply freeze objects. Avoid any where possible; unknown requires checks before use, while never represents a value that cannot occur.",
    code: `let studentName = "Asha"; // inferred string\nlet score: number = 92;\nlet isEnrolled: boolean = true;\nlet nothingHere: null = null;\n\nscore = 95;\n// studentName = 10; // compile-time error\n\nconst student = { name: "Asha", score: 92 };\nstudent.score = 96; // allowed\n// student = {}; // not allowed\n\nlet incoming: unknown = JSON.parse('{"age":20}');\nif (typeof incoming === "object" && incoming !== null && "age" in incoming) {\n  console.log(incoming.age);\n}\n\nfunction fail(message: string): never {\n  throw new Error(message);\n}`,
    explanation: ["string stores text; number stores numeric values; boolean stores true or false.", "The initial value lets TypeScript infer studentName as string.", "The attempted number assignment is rejected because it conflicts with the inferred type.", "unknown is safer than any because you must narrow or check it before use.", "The fail function never completes normally because it always throws."],
    exercise: "Write a function that accepts unknown input and prints it only when typeof input is 'string'. Test it with a string, number and object."
  },
  {
    id: "arrays-tuples-objects",
    title: "3. Arrays, tuples and object types",
    concept: "An array describes a collection of values of one element type. A tuple describes a fixed-position sequence, potentially with different types at each position. An object type describes required and optional properties.",
    why: "These types make application data structures explicit. They are useful for products, users, API payloads and React component props.",
    code: `const marks: number[] = [80, 91, 76];\nconst names: Array<string> = ["Asha", "Ravi"];\nconst coordinate: [number, number] = [18.52, 73.85];\n\ntype Book = {\n  id: number;\n  title: string;\n  price: number;\n  inStock?: boolean;\n};\n\nconst book: Book = { id: 1, title: "Clean Code", price: 500 };\nif (book.inStock) console.log("Available");\nconsole.log(book.inStock ?? false);`,
    explanation: ["number[] and Array<number> both describe arrays of numbers.", "coordinate requires two numbers in the declared order.", "The ? makes inStock optional; it may be undefined.", "Check an optional property before relying on it.", "The ?? operator supplies a fallback only for null or undefined."],
    exercise: "Define a Product type with id, name, price and optional description. Create an array containing three products."
  },
  {
    id: "functions",
    title: "4. Functions and typing callbacks",
    concept: "Function parameter and return types describe a function's contract. TypeScript can infer many return types, but explicit return types are helpful for public APIs and teaching. Callback types describe functions passed to other functions.",
    why: "A typed function makes clear what arguments callers must provide and what result they can expect.",
    code: `function add(a: number, b: number): number {\n  return a + b;\n}\n\nconst discount = (price: number, percent = 10): number =>\n  price - (price * percent) / 100;\n\ntype Formatter = (value: number) => string;\nconst rupee: Formatter = value => \`₹\${value.toFixed(2)}\`;\n\nfunction greet(name: string, title?: string): string {\n  return title ? \`Hello \${title} \${name}\` : \`Hello \${name}\`;\n}\n\nfunction total(...values: number[]): number {\n  return values.reduce((sum, value) => sum + value, 0);\n}`,
    explanation: ["add accepts two numbers and returns a number.", "percent has a default value of 10 when omitted or undefined.", "title?: string makes title an optional parameter.", "Formatter describes a function taking a number and returning a string.", "The rest parameter collects remaining arguments into a number array."],
    exercise: "Write a typed function that accepts an array of prices and returns the average. Decide what it should do for an empty array."
  },
  {
    id: "unions-narrowing",
    title: "5. Union, literal types and narrowing",
    concept: "A union allows a value to be one of several types. Literal types restrict values to exact strings or numbers. Narrowing uses runtime checks to identify which union member is currently present.",
    why: "Unions model states such as pending, paid and cancelled. Narrowing lets TypeScript safely expose the properties and methods belonging to the current alternative.",
    code: `type Status = "pending" | "paid" | "cancelled";\n\nfunction showStatus(status: Status): string {\n  switch (status) {\n    case "pending": return "Waiting for payment";\n    case "paid": return "Order confirmed";\n    case "cancelled": return "Order cancelled";\n  }\n}\n\nfunction printId(id: string | number): string {\n  if (typeof id === "number") return id.toFixed(0);\n  return id.toUpperCase();\n}\n\ntype ApiResult =\n  | { kind: "success"; data: string[] }\n  | { kind: "error"; message: string };\n\nfunction renderResult(result: ApiResult): string {\n  if (result.kind === "success") return result.data.join(", ");\n  return result.message;\n}`,
    explanation: ["Status accepts only its three declared strings.", "typeof id === 'number'' narrows id to number in that branch.", "ApiResult is a discriminated union: kind identifies which object shape is present.", "After checking kind, TypeScript knows whether data or message is available."],
    exercise: "Model a payment method as either cash or card, with different fields for each alternative. Write a function that displays the correct details."
  },
  {
    id: "interfaces-aliases",
    title: "6. Interfaces, type aliases and composition",
    concept: "Interfaces describe object shapes and can be extended or implemented by classes. Type aliases can describe object shapes, unions, primitives and tuples. Both are widely used for object contracts.",
    why: "Small reusable contracts can be combined into larger models. Composition and extension reduce duplication and make data expectations clearer.",
    code: `interface Person {\n  name: string;\n  email: string;\n}\ninterface Employee extends Person {\n  employeeId: number;\n}\n\ntype Id = string | number;\ntype Address = { city: string; pinCode: string };\ntype Customer = Person & { address: Address };\n\ninterface Settings {\n  readonly appName: string;\n  theme: "light" | "dark";\n}`, 
    explanation: ["Employee extends Person and adds employeeId.", "Id is a union: it can be a string or a number.", "The & operator combines object requirements into an intersection type.", "readonly prevents reassignment through that typed reference; it is not a runtime freeze."],
    exercise: "Create Author and Book interfaces. Make Book contain an Author property and create a valid book object."
  },
  {
    id: "generics",
    title: "7. Generics",
    concept: "Generics preserve the relationship between inputs and outputs. A generic function or type can work with many types without falling back to any. T is a common name for a generic type parameter.",
    why: "Reusable code can support different data types while still remembering the actual type used for each call. Constraints let you require certain properties from a generic type.",
    code: `function identity<T>(value: T): T {\n  return value;\n}\nconst n = identity<number>(42);\nconst s = identity("hello"); // inferred string\n\nfunction first<T>(items: T[]): T | undefined {\n  return items[0];\n}\n\nfunction getLength<T extends { length: number }>(value: T): number {\n  return value.length;\n}\n\ntype ApiResponse<T> = { data: T; message: string };\nconst response: ApiResponse<string[]> = {\n  data: ["React", "TypeScript"], message: "Loaded"\n};`,
    explanation: ["identity returns the same type it receives.", "TypeScript can infer T from the argument, so explicit <string> is often unnecessary.", "first may return undefined because an array can be empty.", "The extends constraint requires a length property whose type is number.", "ApiResponse<string[]> describes a response whose data is an array of strings."],
    exercise: "Write a generic function that returns the last array item, or undefined for an empty array. Test it with strings and numbers."
  },
  {
    id: "utility-types",
    title: "8. Enums, utility types and mapped types",
    concept: "Enums provide named constants, although string literal unions are often simpler for application states. Utility types transform existing types to create related contracts without repeating properties.",
    why: "A base model can be reused for previews, create forms, partial updates and read-only views. This keeps related types consistent.",
    code: `type User = { id: number; name: string; email: string };\ntype UserPreview = Pick<User, "id" | "name">;\ntype UserDraft = Omit<User, "id">;\ntype PartialUser = Partial<User>;\ntype RequiredUser = Required<PartialUser>;\ntype ReadonlyUser = Readonly<User>;\ntype UserById = Record<number, User>;\n\ntype State = "idle" | "loading" | "success" | "error";\ntype FinishedState = Exclude<State, "idle" | "loading">;\n\nasync function loadBooks() { return ["A", "B"]; }\ntype Books = Awaited<ReturnType<typeof loadBooks>>;`,
    explanation: ["Pick selects named properties from an existing type.", "Omit creates a type without selected properties.", "Partial makes every property optional; Required makes every property required.", "Readonly makes properties read-only through that type; Record defines key and value types.", "Exclude removes union members; Extract keeps matching members; NonNullable removes null and undefined.", "ReturnType obtains a function's return type; Parameters obtains its parameter tuple; Awaited unwraps a Promise result."],
    exercise: "Create a Book type and derive BookCard with only id, title and price using Pick."
  },
  {
    id: "classes",
    title: "9. Classes, access modifiers and inheritance",
    concept: "TypeScript supports JavaScript classes with type annotations, access modifiers, parameter properties, abstract classes and interfaces. A class can implement an interface to promise it provides the required members.",
    why: "Classes group data and behavior when that model is useful. Prefer composition when inheritance does not represent a genuine is-a relationship.",
    code: `interface Payable { pay(): void; }\n\nclass Invoice implements Payable {\n  constructor(\n    public readonly id: number,\n    private amount: number\n  ) {}\n\n  pay(): void {\n    console.log(\`Paid \${this.amount}\`);\n  }\n}\n\nconst invoice = new Invoice(1, 2500);\ninvoice.pay();`,
    explanation: ["implements checks that Invoice provides the pay method required by Payable.", "public is the default and allows access from outside the class.", "private restricts access to the class; protected also allows subclasses to access the member.", "readonly prevents reassignment after initialization.", "TypeScript access modifiers are primarily compile-time checks."],
    exercise: "Create a BankAccount class with private balance, deposit and getBalance methods."
  },
  {
    id: "modules",
    title: "10. Modules, imports and exports",
    concept: "Modules split code into files. Export declarations other files need and import them where used. Named exports are useful for shared utilities and models.",
    why: "Separating models, data and formatting helpers keeps a project easier to navigate and maintain. Type-only imports clearly identify imports used only for type checking.",
    code: `// models.ts\nexport interface Book { id: number; title: string; }\nexport const currency = "INR";\n\n// catalog.ts\nimport { Book, currency } from "./models";\nexport function display(book: Book): string {\n  return \`\${book.title} (\${currency})\`;\n}\n\n// Import only a type\nimport type { Book } from "./models";`,
    explanation: ["export makes a declaration available to other modules.", "import brings an exported declaration into the current file.", "Named imports must match the exported names.", "Use import type when an import is needed only as a type."],
    exercise: "Split a small product app into model, data and formatting modules. Export a Product type and import it in the other files."
  },
  {
    id: "async-fetch",
    title: "11. Async programming, promises and fetch",
    concept: "A Promise represents a value that may become available later. An async function always returns a Promise. await pauses that async function until the Promise settles.",
    why: "Applications request data from servers. Typed asynchronous functions document expected data, while loading and error states help the UI communicate what is happening.",
    code: `type Post = { id: number; title: string };\n\nasync function getPosts(): Promise<Post[]> {\n  const response = await fetch("https://jsonplaceholder.typicode.com/posts");\n  if (!response.ok) throw new Error("Request failed");\n  return response.json() as Promise<Post[]>;\n}\n\ngetPosts()\n  .then(posts => console.log(posts.length))\n  .catch(console.error);`,
    explanation: ["Promise<Post[]> means the function resolves to an array of Post values.", "fetch returns a Promise of a Response object.", "Check response.ok because HTTP error statuses do not automatically reject fetch.", "The assertion on response.json tells the compiler the expected shape; it does not validate server data.", "Validate external data at runtime with explicit checks or a schema library."],
    exercise: "Fetch users from a public API. Display loading, handle errors and display user names after success."
  },
  {
    id: "dom",
    title: "12. DOM types and event handling",
    concept: "TypeScript includes DOM type definitions. Use precise element types with querySelector and handle the possibility that no matching element is found.",
    why: "Precise types provide element-specific properties such as input.value. Null checks prevent code from trying to use an element that does not exist.",
    code: `const button = document.querySelector<HTMLButtonElement>("#save");\nbutton?.addEventListener("click", (event: MouseEvent) => {\n  console.log("Saved", event.currentTarget);\n});\n\nconst input = document.querySelector<HTMLInputElement>("#title");\nconsole.log(input?.value ?? "No title");`,
    explanation: ["HTMLButtonElement describes a button; HTMLInputElement describes an input.", "querySelector can return null if there is no matching element.", "Optional chaining (?.) runs the operation only when the value exists.", "MouseEvent describes the click event here.", "React handlers use React event types such as React.ChangeEvent."],
    exercise: "Create a typed form that reads a name field and updates a message on submit. Handle a missing DOM element safely."
  },
  {
    id: "react-typescript",
    title: "13. React with TypeScript",
    concept: "A React component is a function that returns UI. Type its props with an interface or type alias. React can infer many hook and event types from initial values and JSX attributes.",
    why: "Typed props make component contracts clear. Typed state and events help prevent mistakes when handling user input, rendering lists or calling parent callbacks.",
    code: `import { useState } from "react";\nimport type { ReactNode, ChangeEvent } from "react";\n\ntype PanelProps = { title: string; children: ReactNode };\nfunction Panel({ title, children }: PanelProps) {\n  return <section><h2>{title}</h2>{children}</section>;\n}\n\nfunction Counter() {\n  const [count, setCount] = useState<number>(0);\n  return <button onClick={() => setCount(current => current + 1)}>Count: {count}</button>;\n}\n\nfunction NameField() {\n  const [name, setName] = useState("");\n  function handleChange(event: ChangeEvent<HTMLInputElement>) {\n    setName(event.target.value);\n  }\n  return <input value={name} onChange={handleChange} />;\n}\n\ntype Book = { id: number; title: string };\nfunction BookList({ books }: { books: Book[] }) {\n  return <ul>{books.map(book => <li key={book.id}>{book.title}</li>)}</ul>;\n}`,
    explanation: ["PanelProps defines the title and children accepted by Panel.", "ReactNode is the type for content React can render as children.", "useState<number>(0) declares numeric state; React can also infer number from 0.", "The functional state update receives the previous state and returns the next state.", "ChangeEvent<HTMLInputElement> describes a change event from an input.", "BookList receives an array of Book objects; each list item uses book.id as its key.", "For fetching in effects, track loading and error state and avoid updating state after the component is no longer interested in the request."],
    exercise: "Build a typed BookCard component that accepts a Book and an onAdd callback. The callback must receive the selected book id."
  },
  {
    id: "compiler",
    title: "14. Compiler configuration and common errors",
    concept: "tsconfig.json controls compiler behavior. A strict configuration catches more mistakes. Common options include strict, target, module, moduleResolution, jsx, noEmit and outDir.",
    why: "A consistent compiler configuration gives a project stronger checks. Fix type errors rather than disabling strictness; errors often reveal unclear or unsafe assumptions.",
    code: `{\n  "compilerOptions": {\n    "target": "ES2022",\n    "module": "ESNext",\n    "strict": true,\n    "noEmit": true,\n    "jsx": "react-jsx",\n    "moduleResolution": "Bundler",\n    "skipLibCheck": true\n  }\n}`,
    explanation: ["target controls the JavaScript language version emitted by the compiler.", "module controls the module format; moduleResolution controls how imports are resolved.", "strict enables a family of stronger type checks.", "noEmit prevents TypeScript from writing JavaScript output; Vite can bundle the app separately.", "jsx configures JSX handling; skipLibCheck skips checking declaration files.", "Possibly undefined values need checks; implicit any means a value needs a type or better inference; incompatible assignments mean a value does not match its contract."],
    exercise: "Enable strict mode in a small project and fix every compiler error instead of disabling strictness."
  },
  {
    id: "capstone",
    title: "15. Capstone: typed bookstore data flow",
    concept: "The bookstore capstone combines models, functions, generic response types and React component props. The Book type is a shared contract between the data and UI layers.",
    why: "The same Book type can be reused by a card, list, search function and API response. This keeps the data shape consistent across the application.",
    code: `// types.ts\nexport type Book = {\n  id: number;\n  title: string;\n  author: string;\n  price: number;\n};\n\n// BookCard.tsx\nimport type { Book } from "./types";\ntype Props = { book: Book; onSelect: (id: number) => void };\n\nexport function BookCard({ book, onSelect }: Props) {\n  return (\n    <article>\n      <h2>{book.title}</h2>\n      <p>{book.author}</p>\n      <p>₹{book.price}</p>\n      <button onClick={() => onSelect(book.id)}>View</button>\n    </article>\n  );\n}`,
    explanation: ["Book requires id, title, author and price.", "BookCard receives one Book and an onSelect callback.", "The callback accepts a number, so the parent must provide a compatible function.", "The button reports the selected book id to its parent.", "Possible extensions: optional rating, BookList, typed search and ApiResponse<Book[]> ."],
    exercise: "Add optional rating, create BookList, implement a typed search function and wrap the book array in ApiResponse<Book[]> ."
  }
];

function CodeExample({ code }: { code: string }) {
  return <pre className="ts-code"><code>{code}</code></pre>;
}

function LessonCard({ lesson, number }: { lesson: Lesson; number: number }) {
  const [showDetails, setShowDetails] = useState(true);
  return (
    <article className="ts-lesson" id={lesson.id}>
      <div className="ts-lesson-title"><span>{String(number).padStart(2, "0")}</span><h2>{lesson.title}</h2></div>
      <h3>Concept explained</h3>
      <p>{lesson.concept}</p>
      <aside className="ts-why"><strong>Why is this important?</strong><p>{lesson.why}</p></aside>
      <h3>Example</h3>
      <CodeExample code={lesson.code} />
      <button className="ts-toggle" onClick={() => setShowDetails(v => !v)} aria-expanded={showDetails}>
        {showDetails ? "Hide" : "Show"} line-by-line notes
      </button>
      {showDetails && <ul className="ts-notes">{lesson.explanation.map((item, i) => <li key={i}>{item}</li>)}</ul>}
      <aside className="ts-exercise"><strong>Student practice</strong><p>{lesson.exercise}</p></aside>
    </article>
  );
}

export default function TypeScriptTutorial() {
  const [search, setSearch] = useState("");
  const visibleLessons = lessons.filter(lesson => lesson.title.toLowerCase().includes(search.toLowerCase()));

  return (
    <main className="ts-page">
      <style>{`
        .ts-page{--purple:#6425a8;--deep:#321052;--ink:#242033;--line:#e7e0ee;max-width:1080px;margin:0 auto;padding:28px 20px 60px;color:var(--ink);font-family:Inter,system-ui,-apple-system,"Segoe UI",sans-serif;line-height:1.65}
        .ts-hero{padding:42px;border-radius:22px;color:#fff;background:linear-gradient(130deg,#211036,#6425a8 65%,#9859ca);box-shadow:0 14px 34px #32105224}
        .ts-brand{margin:0 0 10px;color:#eadcff;font-size:.82rem;font-weight:800;letter-spacing:.15em;text-transform:uppercase}
        .ts-hero h1{margin:0;font-size:clamp(2rem,5vw,3.4rem);line-height:1.12}.ts-hero p{max-width:760px;color:#f1e8fb}
        .ts-pills{display:flex;flex-wrap:wrap;gap:9px;margin-top:22px}.ts-pills span{padding:5px 12px;border:1px solid #ffffff66;border-radius:99px;background:#ffffff18;font-size:.9rem}
        .ts-intro,.ts-lesson,.ts-capstone{margin-top:22px;padding:25px;border:1px solid var(--line);border-radius:16px;background:#fff}
        .ts-intro h2,.ts-capstone h2{margin-top:0}.ts-search{box-sizing:border-box;width:100%;margin-top:8px;padding:12px 14px;border:1px solid #cbbbdc;border-radius:9px;font:inherit}
        .ts-lesson-title{display:flex;align-items:center;gap:13px}.ts-lesson-title span{display:grid;place-items:center;flex:0 0 42px;width:42px;height:42px;border-radius:12px;color:#fff;background:var(--purple);font-weight:800}.ts-lesson-title h2{margin:0;color:var(--deep);font-size:1.4rem}
        .ts-lesson h3{margin:23px 0 6px;font-size:1.05rem}.ts-why,.ts-exercise{margin-top:15px;padding:14px 17px;border-radius:11px;background:#f6f0fc}.ts-why p,.ts-exercise p{margin:5px 0 0}.ts-code{overflow:auto;margin:12px 0;padding:18px;border-radius:11px;color:#f4efff;background:#181323;font: .88rem/1.65 ui-monospace,SFMono-Regular,Consolas,monospace;white-space:pre}.ts-toggle{margin-top:10px;padding:8px 13px;border:1px solid #bda5d5;border-radius:8px;color:var(--deep);background:#fff;cursor:pointer;font:inherit}.ts-notes{padding-left:22px}.ts-notes li{margin:7px 0}.ts-exercise{background:#eff8f2}.ts-capstone ul{padding-left:22px}.ts-footer{margin-top:30px;color:#777;text-align:center;font-size:.9rem}
        @media(max-width:640px){.ts-page{padding:14px 11px 40px}.ts-hero{padding:27px 21px}.ts-lesson,.ts-intro,.ts-capstone{padding:18px}.ts-lesson-title h2{font-size:1.18rem}}
      `}</style>

      <header className="ts-hero">
        <p className="ts-brand">SkyNetix Systems · Student Learning Series</p>
        <h1>TypeScript Tutorial</h1>
        <p>From JavaScript fundamentals to typed React applications. Learn the concept, study the example, understand why it matters and practise it yourself.</p>
        <div className="ts-pills"><span>15 modules</span><span>Concepts + examples</span><span>Student exercises</span><span>React + TypeScript</span></div>
      </header>

      <section className="ts-intro">
        <h2>How to use this tutorial</h2>
        <ol>
          <li>Read the explanation before looking at the code.</li>
          <li>Type each example yourself instead of only copying it.</li>
          <li>Predict what the code will do, then run the TypeScript compiler.</li>
          <li>Change a value and observe the output or compiler error.</li>
          <li>Complete the exercise before moving to the next module.</li>
        </ol>
        <p><strong>Remember:</strong> TypeScript checks many mistakes before execution, but type annotations do not validate untrusted API data at runtime.</p>
        <label htmlFor="ts-search"><strong>Find a module</strong></label>
        <input id="ts-search" className="ts-search" type="search" value={search} onChange={event => setSearch(event.target.value)} placeholder="Search module titles: generics, React, functions..." />
      </section>

      {visibleLessons.map((lesson, index) => <LessonCard key={lesson.id} lesson={lesson} number={index + 1} />)}
      {visibleLessons.length === 0 && <section className="ts-intro">No module title matches “{search}”. Try another topic.</section>}

      <section className="ts-capstone">
        <h2>Final capstone: Typed bookstore data flow</h2>
        <p>Build a small bookstore interface using TypeScript and React. This project combines the shared Book model, typed props, callbacks, arrays, utility types and generic API response types.</p>
        <h3>Project milestones</h3>
        <ol>
          <li><strong>Models:</strong> Create Book, Author and ApiResponse types.</li>
          <li><strong>Sample data:</strong> Create a typed array containing at least five books.</li>
          <li><strong>Components:</strong> Build BookCard and BookList with typed props.</li>
          <li><strong>Interaction:</strong> Add an onSelect callback and show the selected book.</li>
          <li><strong>Search:</strong> Write a typed function that searches by title or author.</li>
          <li><strong>Async states:</strong> Model loading, success and error using a discriminated union.</li>
          <li><strong>Quality:</strong> Enable strict compiler checks and fix the errors.</li>
        </ol>
        <h3>Completion checklist</h3>
        <ul>
          <li>Component props have meaningful types.</li><li>No unnecessary use of any.</li><li>Optional values are checked.</li><li>Lists use stable keys.</li><li>Loading and error states are represented.</li><li>Students can explain the code, not merely run it.</li>
        </ul>
      </section>
      <footer className="ts-footer">SkyNetix Systems · TypeScript Student Tutorial</footer>
    </main>
  );
}
