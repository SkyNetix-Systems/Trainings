import { useState } from "react";

const NewTodoForm = (props) => {
  const [description, setDescription] = useState("");
  const [assigned, setAssigned] = useState("");

  const submitTodo = (event) => {
    event.preventDefault();

    if (description.trim() !== "" && assigned.trim() !== "") {
      props.addTodo(description.trim(), assigned.trim());

      setDescription("");
      setAssigned("");
    }
  };

  return (
    <div className="mt-5">
      <form onSubmit={submitTodo}>
        <div className="mb-3">
          <label className="form-label">Assigned</label>

          <input
            type="text"
            className="form-control"
            required
            value={assigned}
            onChange={(e) => setAssigned(e.target.value)}
          />
        </div>

        <div className="mb-3">
          <label className="form-label">Description</label>

          <textarea
            className="form-control"
            rows={3}
            required
            value={description}
            onChange={(e) => setDescription(e.target.value)}
          />
        </div>

        <button type="submit" className="btn btn-primary mt-3">
          Add Todo
        </button>
      </form>
    </div>
  );
};

export default NewTodoForm;
