form.addEventListener("submit", e => { e.preventDefault(); message.textContent = `Hello ${nameInput.value.trim()}`; });
