import "./App.css";

function App() {
  return (
    <div className="full-table">
      <div>
        <div>
          <h3>Your Todo's</h3>
        </div>
        <div>
          <table>
            <thead>
              <tr>
                <th>Sr #</th>
                <th>Description</th>
                <th>Assigned To</th>
              </tr>
            </thead>
            <tbody>
              <tr>
                <td>1.</td>
                <td>JavaScript Tutorial</td>
                <td>Akhilesh</td>
              </tr>
              <tr>
                <td>2.</td>
                <td>Feed Dog</td>
                <td>Ishan</td>
              </tr>
              <tr>
                <td>3.</td>
                <td>Get Haircut</td>
                <td>Sandip</td>
              </tr>
            </tbody>
          </table>
        </div>
      </div>
    </div>
  );
}

export default App;
