# Full-Stack Development Environment Setup
## React + Java Spring Boot — Student Installation Guide

**Audience:** Beginners learning full-stack development  
**Recommended operating system:** Windows 10/11 (64-bit)  
**Stack:** Java 21 LTS + Spring Boot + React + TypeScript/JavaScript + Git + Docker

> Follow the steps in order. Use the official download pages linked below. During installation, choose the options described in this guide. If you already have a tool installed, verify its version before reinstalling it.

---

## 1. What you will install

| Tool | Why you need it | Required? |
|---|---|---|
| Java JDK 21 (LTS) | Runs Java and Spring Boot applications | Yes |
| IntelliJ IDEA | Write, run and debug Java/Spring Boot code | Yes |
| Node.js LTS + npm | Runs React tooling and installs frontend packages | Yes |
| Visual Studio Code | Write and debug React/TypeScript code | Recommended |
| Git | Version control and GitHub collaboration | Yes |
| Docker Desktop | Run databases and other services in containers | Recommended; required when the course uses containers |
| GitHub account | Host repositories and submit/share assignments | Yes |
| Postman | Test backend REST APIs | Recommended |
| Google Chrome | Browser and React developer tools | Yes |
| Windows Terminal / PowerShell | Run commands | Windows built-in tools are sufficient |

### Official download links

- Java JDK (Eclipse Temurin): https://adoptium.net/temurin/releases/
- IntelliJ IDEA: https://www.jetbrains.com/idea/download/
- Node.js: https://nodejs.org/en/download/
- Visual Studio Code: https://code.visualstudio.com/Download
- Git: https://git-scm.com/downloads
- Docker Desktop: https://www.docker.com/products/docker-desktop/
- GitHub: https://github.com/
- Postman: https://www.postman.com/downloads/
- Google Chrome: https://www.google.com/chrome/
- Windows Terminal: https://aka.ms/terminal

**Version guidance:** Prefer Java 21 LTS and the current Node.js LTS release. Use the versions specified by your instructor or project if they differ. Avoid installing multiple Java versions unless you know how to manage `JAVA_HOME` and `PATH`.

---

## 2. Prepare Windows before installing

1. Sign in to Windows with an account that can install applications.
2. Run Windows Update and restart if updates are pending.
3. Keep at least 15–20 GB of free disk space for tools, dependencies and project files. Docker images can require additional space.
4. Create a development folder, for example:

```text
C:\dev
```

5. Save your course projects inside `C:\dev`. Avoid working inside `Program Files`, the Windows folder, or deeply nested folders.

### Open a terminal

- Press **Windows**, type `PowerShell`, and open Windows PowerShell.
- Or open **Windows Terminal** and choose PowerShell.
- In this guide, commands are entered in PowerShell unless stated otherwise.

---

## 3. Install Java JDK 21

Java is the programming language and runtime used by the Spring Boot backend. Install a **JDK** (Java Development Kit), not only a JRE.

### Download and install

1. Open https://adoptium.net/temurin/releases/
2. Select:
   - Version: **21 – LTS**
   - Operating system: **Windows**
   - Architecture: **x64** (for most Intel/AMD Windows laptops)
   - Package: **JDK**
   - Installer: **.msi**
3. Download and run the installer.
4. Keep the default installation folder.
5. If the installer offers options to set `JAVA_HOME` and add Java to `PATH`, enable them.
6. Complete the installation.

### Verify Java

Close and reopen PowerShell, then run:

```powershell
java -version
javac -version
```

You should see version **21** in both outputs.

Check the Java home variable:

```powershell
$env:JAVA_HOME
```

If it is empty, configure it:

1. Search Windows for **Edit the system environment variables**.
2. Select **Environment Variables**.
3. Under **System variables**, select **New** (or edit if it already exists):
   - Variable name: `JAVA_HOME`
   - Variable value: your JDK 21 installation folder, for example `C:\Program Files\Eclipse Adoptium\jdk-21...`
4. Select the `Path` variable under System variables, choose **Edit**, then **New** and add:

```text
%JAVA_HOME%\bin
```

5. Confirm all dialogs and reopen PowerShell.
6. Run `java -version` and `javac -version` again.

> The example JDK folder name varies by installer version. Use the actual folder on your computer, not the example text.

### Create and run your first Java program

Create `C:\dev\Hello.java` with this content:

```java
public class Hello {
    public static void main(String[] args) {
        System.out.println("Hello, Java!");
    }
}
```

In PowerShell:

```powershell
cd C:\dev
javac Hello.java
java Hello
```

Expected output:

```text
Hello, Java!
```

---

## 4. Install IntelliJ IDEA for Java and Spring Boot

IntelliJ IDEA is the primary IDE for the Java backend.

### Download and install

1. Open https://www.jetbrains.com/idea/download/
2. Download IntelliJ IDEA for Windows.
3. Run the installer.
4. If offered, enable:
   - Add launcher to PATH (optional)
   - Add “Open Folder as Project” (useful)
   - Associate `.java` files (optional)
5. Finish installation and launch IntelliJ IDEA.
6. Sign in or choose the available licensing option. Check JetBrains' current licensing terms; some features and editions may require a paid subscription.

### First launch

1. Choose a theme.
2. Open **Plugins** and search for **Spring** support if it is not already available in your edition.
3. Open **File → Project Structure → SDKs** (menu wording may vary).
4. Confirm that JDK 21 is detected. If not, add the JDK folder you installed in Step 3.

### Create a simple Java project

1. Select **New Project**.
2. Choose **Java**.
3. Set the project name to `hello-java`.
4. Select JDK 21.
5. Create the project.
6. Add a Java class with a `main` method and run it using the green Run icon.

### Create a Spring Boot project

The easiest beginner route is Spring Initializr:

1. Open https://start.spring.io/
2. Choose:
   - Project: **Maven**
   - Language: **Java**
   - Spring Boot: the stable version recommended by your instructor
   - Group: `com.skynetix`
   - Artifact: `student-api`
   - Packaging: **Jar**
   - Java: **21**
3. Add dependencies:
   - **Spring Web**
   - **Spring Boot DevTools** (optional for development)
4. Select **Generate** and download the ZIP.
5. Extract it to `C:\dev\student-api`.
6. In IntelliJ, choose **Open** and select the extracted project folder.
7. Allow Maven to download dependencies.
8. Open the main application class (usually `StudentApiApplication.java`) and click Run.

When the application starts, look for a message indicating that the embedded server has started. The default web port is usually `8080`.

> Use the Spring Boot version compatible with the Java version and course instructions. Do not select a milestone or snapshot version for ordinary coursework.

---

## 5. Install Node.js and npm

Node.js runs the React development tools. npm is the package manager used to install React libraries.

### Download and install

1. Open https://nodejs.org/en/download/
2. Download the current **LTS** Windows installer (`.msi`).
3. Run the installer and keep the standard options.
4. Allow the installer to add Node.js to `PATH`.
5. Finish and reopen PowerShell.

### Verify installation

```powershell
node --version
npm --version
```

Both commands should print version numbers.

If PowerShell says a command is not recognized, close all terminal windows, reopen PowerShell and try again. If it still fails, check that Node.js is installed and its folder is in `PATH`.

### Create your first React application with Vite

Vite is a modern frontend build tool.

```powershell
cd C:\dev
npm create vite@latest student-frontend -- --template react-ts
cd student-frontend
npm install
npm run dev
```

For a JavaScript-only template, use `--template react` instead of `--template react-ts`.

1. Keep the terminal running.
2. Open the local URL printed by Vite, commonly `http://localhost:5173/`.
3. You should see the starter React page.
4. To stop the server, return to the terminal and press **Ctrl + C**.

---

## 6. Install Visual Studio Code

VS Code is a lightweight editor commonly used for React, JavaScript, TypeScript, HTML and CSS.

### Download and install

1. Open https://code.visualstudio.com/Download
2. Download the Windows installer.
3. Run it.
4. Recommended setup options:
   - Add to PATH
   - Add “Open with Code” to the file context menu
   - Register Code as an editor
5. Complete installation and launch VS Code.

### Install useful extensions

Open VS Code → **Extensions** (the four-square icon) and search for these extensions by name:

| Extension | Purpose |
|---|---|
| ES7+ React/Redux/React-Native snippets | React code snippets |
| Prettier - Code formatter | Consistent code formatting |
| ESLint | JavaScript/TypeScript code-quality feedback |
| GitLens | Helpful Git history and blame information |
| Docker | View and manage Docker resources |
| Extension Pack for Java | Optional Java support if you choose to use VS Code for Java |

Install extensions from the official VS Code Marketplace. Extension availability and publishers can change, so check the publisher before installing.

### Open your React project

```powershell
cd C:\dev\student-frontend
code .
```

If `code` is not recognized, open VS Code and use **File → Open Folder**, then select `C:\dev\student-frontend`.

---

## 7. Install Git

Git tracks changes in your source code. You will use it to save versions of your work and collaborate through GitHub.

### Download and install

1. Open https://git-scm.com/downloads
2. Select Windows and download Git for Windows.
3. Run the installer.
4. The default options are suitable for beginners.
5. When asked to choose an editor, you may select Visual Studio Code if it is listed.
6. Finish installation and reopen PowerShell.

### Verify Git

```powershell
git --version
```

### Configure your identity

Use the name and email associated with your GitHub account:

```powershell
git config --global user.name "Your Name"
git config --global user.email "your-email@example.com"
```

Check the configuration:

```powershell
git config --global --list
```

### Create a GitHub account

1. Open https://github.com/
2. Select **Sign up**.
3. Verify your email address.
4. Enable two-factor authentication if possible.
5. Keep your password and recovery codes private. Never put credentials in source code.

### Create your first repository

1. Sign in to GitHub.
2. Select **New repository**.
3. Repository name: `student-frontend`.
4. Choose **Public** if your instructor asks for a public student portfolio, otherwise choose **Private**.
5. Do not add a README if you have already created a local project with files and will push that existing project.
6. Create the repository and copy its HTTPS URL.

In PowerShell, from your project folder:

```powershell
cd C:\dev\student-frontend
git init
git add .
git commit -m "Initial React project"
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/student-frontend.git
git push -u origin main
```

Replace `YOUR-USERNAME` with your GitHub username and use the repository URL GitHub provides.

If GitHub asks you to authenticate, follow its browser sign-in flow. Do not paste a GitHub password into the terminal as a substitute for authentication.

### Everyday Git commands

```powershell
git status
git add .
git commit -m "Describe your changes"
git push
git pull
```

- `git status`: shows changed files.
- `git add .`: stages changes in the current project.
- `git commit`: records a local snapshot.
- `git push`: uploads commits to GitHub.
- `git pull`: downloads and integrates remote changes.

---

## 8. Install Docker Desktop

Docker packages applications and their dependencies into containers. In this course, Docker may be used to run a database or other supporting services without manually installing them on Windows.

### Windows prerequisites

Docker Desktop on Windows commonly uses the WSL 2 backend. Check that:
- Your Windows edition and version meet Docker's current requirements.
- Hardware virtualization is enabled in BIOS/UEFI.
- WSL 2 is installed and working.

Official requirements and instructions:
- Docker Desktop: https://docs.docker.com/desktop/setup/install/windows-install/
- WSL installation: https://learn.microsoft.com/windows/wsl/install

### Install WSL 2

Open PowerShell **as Administrator** and run:

```powershell
wsl --install
```

Restart Windows if requested. Then open PowerShell and run:

```powershell
wsl --status
```

If WSL is already installed, Windows may report that no further action is needed. Follow Microsoft's instructions if your Windows version requires a different update or setup step.

### Install Docker Desktop

1. Open https://www.docker.com/products/docker-desktop/
2. Download Docker Desktop for Windows.
3. Run the installer.
4. Select the WSL 2 backend if the installer asks.
5. Complete installation and restart if requested.
6. Start Docker Desktop.
7. Accept the terms and wait until Docker reports that it is running.

### Verify Docker

Open PowerShell:

```powershell
docker --version
docker compose version
docker run hello-world
```

The final command downloads and runs a small test image. A successful message confirms that Docker can run a container.

> Docker Desktop licensing has conditions for some organizations and larger businesses. Students using it for learning should still read the current terms: https://www.docker.com/legal/docker-subscription-service-agreement/

---

## 9. Install Postman to test APIs

Postman helps you send HTTP requests to your Spring Boot REST APIs.

1. Open https://www.postman.com/downloads/
2. Download and install Postman for Windows.
3. Launch it and sign in or use the available local-use option.
4. Create a new HTTP request.
5. Select a method such as `GET`.
6. Enter a URL such as `http://localhost:8080/`.
7. Select **Send**.

A request will only return useful data if your Spring Boot application has an endpoint at that URL. You will create API endpoints during the backend lessons.

---

## 10. Install Google Chrome

1. Open https://www.google.com/chrome/
2. Download and install Chrome.
3. Open your React app in Chrome.
4. Press **F12** or **Ctrl + Shift + I** to open Developer Tools.
5. Use:
   - **Console** to inspect JavaScript errors and logs.
   - **Elements** to inspect HTML and CSS.
   - **Network** to inspect API requests and responses.

Optional: install the React Developer Tools extension from the Chrome Web Store:
https://chromewebstore.google.com/detail/react-developer-tools/

---

## 11. Understand how the frontend and backend work together

During development, React and Spring Boot normally run as two separate applications:

| Application | Typical local address | Responsibility |
|---|---|---|
| React + Vite | `http://localhost:5173` | User interface |
| Spring Boot | `http://localhost:8080` | REST APIs and business logic |

The React application sends HTTP requests to Spring Boot. Spring Boot processes the request and returns data, commonly as JSON.

Example flow:

```text
Student opens React page
        |
        v
React component sends HTTP request
        |
        v
Spring Boot REST controller
        |
        v
Service layer / business logic
        |
        v
Repository / database
        |
        v
Spring Boot returns JSON
        |
        v
React displays the result
```

### Important: CORS

Because the frontend and backend use different local ports, the browser may enforce Cross-Origin Resource Sharing (CORS). When you reach the API integration lesson, your instructor will show you how to configure CORS in Spring Boot or use a Vite development proxy. Do not disable browser security to work around CORS.

---

## 12. Recommended project folder structure

Keep frontend and backend projects organized:

```text
C:\dev\
    fullstack-student-project\
        frontend\
        backend\
        README.md
```

Example:
- `frontend`: React application created with Vite.
- `backend`: Spring Boot application created with Spring Initializr.
- `README.md`: project description, setup instructions and run commands.

You can create the root folder and open it in VS Code:

```powershell
mkdir C:\dev\fullstack-student-project
cd C:\dev\fullstack-student-project
mkdir frontend
mkdir backend
code .
```

Create the React app inside `frontend` and the Spring Boot project inside `backend`. If you use Spring Initializr, extract its generated project into the `backend` folder.

---

## 13. Common problems and fixes

### `java` is not recognized

- Reopen PowerShell after installing Java.
- Check that `JAVA_HOME` points to the JDK folder.
- Check that `%JAVA_HOME%\bin` is in the system `Path`.
- Run `java -version` again.

### `javac` is not recognized

You may have installed a JRE instead of a JDK, or your Java `Path` is incorrect. Install a JDK and check `JAVA_HOME`.

### `node` or `npm` is not recognized

- Reopen PowerShell.
- Confirm Node.js installation completed.
- Check that the Node.js installation directory is in `Path`.
- Verify with `node --version` and `npm --version`.

### IntelliJ cannot find the JDK

- Open Project Structure / SDK settings.
- Add the installed JDK 21 folder.
- Set it as the project SDK.
- Check the project's language level if necessary.

### Maven dependencies are not downloading

- Check your internet connection.
- Wait for Maven sync to finish.
- In IntelliJ, use the Maven tool window to reload the project.
- Check whether a proxy or company network is blocking Maven Central.

### Docker says virtualization is disabled

- Enable Intel VT-x or AMD-V/SVM in BIOS/UEFI.
- Check Windows virtualization features and WSL 2 requirements.
- Restart Windows and Docker Desktop.
- Follow the official Docker troubleshooting guide: https://docs.docker.com/desktop/troubleshoot-and-support/troubleshoot/

### Port 8080 or 5173 is already in use

Another application may already be using the port. Stop the other application or configure your project to use a different port. Do not terminate unknown processes.

### Git push is rejected

Run:

```powershell
git status
git pull --rebase
```

Resolve any reported conflicts, then:

```powershell
git push
```

If you are unsure how to resolve a conflict, ask your instructor before overwriting remote work.

---

## 14. Final environment verification checklist

Complete this checklist before the first full-stack practical.

- [ ] Java JDK 21 installed.
- [ ] `java -version` works.
- [ ] `javac -version` works.
- [ ] `JAVA_HOME` is configured.
- [ ] IntelliJ IDEA installed.
- [ ] IntelliJ detects JDK 21.
- [ ] A basic Java program runs.
- [ ] A Spring Boot project opens and runs.
- [ ] Node.js LTS installed.
- [ ] `node --version` works.
- [ ] `npm --version` works.
- [ ] A React app starts with `npm run dev`.
- [ ] VS Code installed.
- [ ] Recommended VS Code extensions installed.
- [ ] Git installed.
- [ ] Git name and email configured.
- [ ] GitHub account created.
- [ ] A test project is pushed to GitHub.
- [ ] Docker Desktop installed (if required for the course).
- [ ] `docker run hello-world` works (if Docker is required).
- [ ] Postman installed.
- [ ] Google Chrome installed.

---

## 15. First-day practical assignment

Do these tasks in order:

1. Create a folder named `C:\dev\fullstack-student-project`.
2. Create a React + TypeScript application using Vite inside `frontend`.
3. Run the React app and open it in Chrome.
4. Create a Spring Boot project using Spring Initializr inside `backend`.
5. Run the Spring Boot application from IntelliJ.
6. Create a GitHub repository for your project.
7. Commit and push your initial project to GitHub.
8. Add a `README.md` describing how to run the frontend and backend.

### Suggested README content

```markdown
# Full Stack Student Project

## Technology Stack
- React
- TypeScript
- Java 21
- Spring Boot
- Maven
- Git and GitHub

## Run the Frontend
cd frontend
npm install
npm run dev

## Run the Backend
Open the backend folder in IntelliJ IDEA.
Run the Spring Boot main application class.
```

---

## 16. Official documentation for continued learning

- Java documentation: https://docs.oracle.com/en/java/
- Spring Boot reference: https://docs.spring.io/spring-boot/index.html
- Spring Initializr: https://start.spring.io/
- React documentation: https://react.dev/learn
- TypeScript documentation: https://www.typescriptlang.org/docs/
- Vite documentation: https://vite.dev/guide/
- Node.js documentation: https://nodejs.org/en/learn/
- IntelliJ IDEA help: https://www.jetbrains.com/help/idea/
- VS Code documentation: https://code.visualstudio.com/docs
- Git documentation: https://git-scm.com/doc
- GitHub Docs: https://docs.github.com/
- Docker documentation: https://docs.docker.com/
- Postman Learning Center: https://learning.postman.com/

---

**SkyNetix Systems — Full-Stack Development Student Setup Guide**  
*Install from official sources, verify each tool, and keep your project files organized.*
