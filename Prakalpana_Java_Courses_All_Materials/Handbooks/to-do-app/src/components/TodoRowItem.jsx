export const TodoRowItem = (props) => {
  return (
    <tr>
      <td>{props.todo.rowNumber}</td>
      <td>{props.todo.rowDescription}</td>
      <td>{props.todo.rowAssignedTo}</td>
    </tr>
  );
};
