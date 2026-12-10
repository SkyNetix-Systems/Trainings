import { useEffect, useState } from 'react';
import axios from 'axios';

const API_URL = 'http://localhost:8080/api/employees';
const emptyForm = { name: '', email: '', department: '' };

export default function App() {
  const [employees, setEmployees] = useState([]);
  const [form, setForm] = useState(emptyForm);
  const [editingId, setEditingId] = useState(null);
  const [error, setError] = useState('');
  const [loading, setLoading] = useState(false);

  async function loadEmployees() {
    try {
      setError('');
      const response = await axios.get(API_URL);
      setEmployees(response.data);
    } catch {
      setError('Cannot connect to Spring Boot. Start the backend on port 8080.');
    }
  }

  useEffect(() => {
    loadEmployees();
  }, []);

  function handleChange(event) {
    setForm({ ...form, [event.target.name]: event.target.value });
  }

  async function handleSubmit(event) {
    event.preventDefault();
    setLoading(true);
    setError('');

    try {
      if (editingId === null) {
        await axios.post(API_URL, form);
      } else {
        await axios.put(`${API_URL}/${editingId}`, form);
      }
      setForm(emptyForm);
      setEditingId(null);
      await loadEmployees();
    } catch {
      setError('Unable to save employee. Please check the backend.');
    } finally {
      setLoading(false);
    }
  }

  function startEdit(employee) {
    setEditingId(employee.id);
    setForm({
      name: employee.name,
      email: employee.email,
      department: employee.department
    });
    window.scrollTo({ top: 0, behavior: 'smooth' });
  }

  function cancelEdit() {
    setEditingId(null);
    setForm(emptyForm);
  }

  async function deleteEmployee(id) {
    if (!window.confirm('Delete this employee?')) return;

    try {
      await axios.delete(`${API_URL}/${id}`);
      await loadEmployees();
    } catch {
      setError('Unable to delete employee.');
    }
  }

  return (
    <main className="page">
      <header className="header">
        <div>
          <p className="eyebrow">SKYNETIX • STUDENT MINI PROJECT</p>
          <h1>Employee Management</h1>
          <p className="subtitle">React + Spring Boot + H2 Database</p>
        </div>
        <span className="count">{employees.length} employees</span>
      </header>

      {error && <div className="error">{error}</div>}

      <section className="card">
        <h2>{editingId === null ? 'Add Employee' : 'Update Employee'}</h2>
        <form onSubmit={handleSubmit}>
          <div className="form-grid">
            <label>
              Name
              <input name="name" value={form.name} onChange={handleChange}
                placeholder="Enter employee name" required />
            </label>
            <label>
              Email
              <input name="email" type="email" value={form.email}
                onChange={handleChange} placeholder="Enter email address" required />
            </label>
            <label>
              Department
              <input name="department" value={form.department}
                onChange={handleChange} placeholder="e.g. Engineering" required />
            </label>
          </div>
          <div className="actions">
            <button type="submit" disabled={loading}>
              {loading ? 'Saving...' : editingId === null ? 'Add Employee' : 'Save Changes'}
            </button>
            {editingId !== null && (
              <button type="button" className="secondary" onClick={cancelEdit}>
                Cancel
              </button>
            )}
          </div>
        </form>
      </section>

      <section className="card">
        <div className="section-heading">
          <h2>Employee List</h2>
          <button className="secondary refresh" onClick={loadEmployees}>Refresh</button>
        </div>

        {employees.length === 0 ? (
          <p className="empty">No employees found. Add your first employee above.</p>
        ) : (
          <div className="table-wrap">
            <table>
              <thead>
                <tr>
                  <th>ID</th>
                  <th>Name</th>
                  <th>Email</th>
                  <th>Department</th>
                  <th>Actions</th>
                </tr>
              </thead>
              <tbody>
                {employees.map(employee => (
                  <tr key={employee.id}>
                    <td>{employee.id}</td>
                    <td>{employee.name}</td>
                    <td>{employee.email}</td>
                    <td>{employee.department}</td>
                    <td className="row-actions">
                      <button className="small secondary" onClick={() => startEdit(employee)}>
                        Edit
                      </button>
                      <button className="small danger" onClick={() => deleteEmployee(employee.id)}>
                        Delete
                      </button>
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        )}
      </section>

      <footer>Backend API: <code>http://localhost:8080/api/employees</code></footer>
    </main>
  );
}
