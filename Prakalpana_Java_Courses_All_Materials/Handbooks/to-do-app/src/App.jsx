import "./App.css";
import TypeScriptTutorial from "./resources/ts-tutorial";

function App() {
  return (
    <>
      {/* TypeScript Tutorial Component */}
      {/* <TypeScriptTutorial /> */}

      {/* Todo Table */}
      <div className="full-table">
        <div>
          <h3>Your Todos</h3>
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
                <td>Learn JavaScript</td>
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
    </>
  );
}

export default App;
