setItems(old => [...old, newItem]);
setItems(old => old.filter(item => item.id !== id));
