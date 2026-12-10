import { TodoRowItem } from "./TodoRowItem";

const TodoTable = ({ todos }) => {
  return (
    <table className="table table-striped">
      <thead>
        <tr>
          <th>Sr #</th>
          <th>Description</th>
          <th>Assigned To</th>
        </tr>
      </thead>

      <tbody>
        {todos.map((todo) => (
          <TodoRowItem key={todo.rowNumber} todo={todo} />
        ))}
      </tbody>
    </table>
  );
};

export default TodoTable;
