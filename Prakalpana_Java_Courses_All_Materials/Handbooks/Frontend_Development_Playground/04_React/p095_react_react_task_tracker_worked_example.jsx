const [task, setTask] = useState("");
const [tasks, setTasks] = useState([]);
function addTask(e) {
 e.preventDefault();
 if (!task.trim()) return;
 setTasks(old => [...old, task.trim()]);
 setTask("");
}
