form.addEventListener("submit", event => {
 event.preventDefault();
 const value = input.value.trim();
 if (!value) return;
 const li = document.createElement("li");
 li.textContent = value;
 li.addEventListener("click", () => li.classList.toggle("done"));
 list.appendChild(li);
 input.value = "";
});
