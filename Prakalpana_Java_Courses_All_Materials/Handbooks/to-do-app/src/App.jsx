import { useState } from "react";
import "./App.css";
import TodoTable from "./components/TodoTable";
import NewTodoForm from "./components/NewTodoForm";

const todos = [
  {
    rowNumber: "1",
    rowDescription: "Learn JavaScript",
    rowAssignedTo: "Akhilesh",
  },
  {
    rowNumber: "2",
    rowDescription: "Feed Dog",
    rowAssignedTo: "Ishan",
  },
  {
    rowNumber: "3",
    rowDescription: "Get Haircut",
    rowAssignedTo: "Sandip",
  },
];

function App() {
  const [todoList, setTodoList] = useState(todos);

  const addTodo = (description, assigned) => {
    const newTodo = {
      rowNumber: (todoList.length + 1).toString(),
      rowDescription: description,
      rowAssignedTo: assigned,
    };

    setTodoList((previousTodos) => [...previousTodos, newTodo]);
  };

  return (
    <div className="full-table">
      <h3>Your Todos</h3>

      <TodoTable todos={todoList} />

      <NewTodoForm addTodo={addTodo} />
    </div>
  );
}

export default App;
