# Integrated project briefs

## Source PDF page 97

SkyNetix Systems LLP | Detailed Front-End Beginner Course
Page 102
PART 5 — INTEGRATED PROJECTS
Project 1 — Student profile website
Build a personal profile with About, Skills, Projects and Contact sections.
Why this matters
This project combines multiple concepts into a practical result. Build it in small steps and test after each step.
Worked example
<header><h1>My Profile</h1></header>
<main><section><h2>About me</h2><p>I am a learner.</p></section>
<section><h2>Skills</h2><ul><li>HTML</li><li>CSS</li></ul></section></main>
Line-by-line understanding
• Use semantic HTML regions.
• Add a list and an image with alt text.
• Style the page with a centered card.
• Make it readable on a phone.
Practice tasks
• Add a project link.
• Add a contact form.
SkyNetix Systems LLP | Detailed Front-End Beginner Course                                      Page 97 of 107


---

## Source PDF page 98

SkyNetix Systems LLP | Detailed Front-End Beginner Course
Page 103
Project 2 — Responsive course cards
Create a catalogue with four cards for HTML, CSS, JavaScript and React.
Why this matters
This project combines multiple concepts into a practical result. Build it in small steps and test after each step.
Worked example
<section class="cards">
<article class="card"><h2>HTML</h2><p>Structure pages</p></article>
<article class="card"><h2>CSS</h2><p>Style pages</p></article>
</section>
Line-by-line understanding
• Use Grid or Flexbox.
• Keep card spacing consistent.
• Use a media query for small screens.
Practice tasks
• Add course duration and a call-to-action link.
• Add hover feedback.
SkyNetix Systems LLP | Detailed Front-End Beginner Course                                      Page 98 of 107


---

## Source PDF page 99

SkyNetix Systems LLP | Detailed Front-End Beginner Course
Page 104
Project 3 — JavaScript task list
Create a list where a user can add a task and mark it complete.
Why this matters
This project combines multiple concepts into a practical result. Build it in small steps and test after each step.
Worked example
form.addEventListener("submit", e => {
 e.preventDefault();
 const value = input.value.trim();
 if (!value) return;
 const li = document.createElement("li");
 li.textContent = value;
 list.appendChild(li);
 input.value = "";
});
Line-by-line understanding
• Prevent the page reload.
• Reject empty input.
• Create a new list item.
• Add a click event to mark it done.
Practice tasks
• Add a delete button.
• Display the number of tasks.
SkyNetix Systems LLP | Detailed Front-End Beginner Course                                      Page 99 of 107


---

## Source PDF page 100

SkyNetix Systems LLP | Detailed Front-End Beginner Course
Page 105
Project 4 — React course enquiry form
Build a controlled form with name, email and a confirmation message.
Why this matters
This project combines multiple concepts into a practical result. Build it in small steps and test after each step.
Worked example
const [name, setName] = useState("");
const [sent, setSent] = useState(false);
function submit(e) { e.preventDefault(); setSent(true); }
Line-by-line understanding
• Keep input values in state.
• Handle submit with onSubmit.
• Show confirmation after submission.
• Use labels and required fields.
Practice tasks
• Add a course dropdown.
• Clear the form after submission.
SkyNetix Systems LLP | Detailed Front-End Beginner Course                                      Page 100 of 107


---

## Source PDF page 101

SkyNetix Systems LLP | Detailed Front-End Beginner Course
Page 106
Project 5 — React task tracker
Extend the React task tracker with complete and delete actions.
Why this matters
This project combines multiple concepts into a practical result. Build it in small steps and test after each step.
Worked example
function toggle(id) {
 setTasks(old => old.map(t => t.id === id ? {...t, done: !t.done} : t));
}
function remove(id) {
 setTasks(old => old.filter(t => t.id !== id));
}
Line-by-line understanding
• Use a stable ID for every task.
• Use map to update one item.
• Use filter to remove one item.
• Do not mutate state directly.
Practice tasks
• Add All, Active and Completed filters.
• Show a completed-task count.
SkyNetix Systems LLP | Detailed Front-End Beginner Course                                      Page 101 of 107
