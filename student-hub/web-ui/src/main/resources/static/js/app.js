document.addEventListener('DOMContentLoaded', function() {
    loadNotes();
    loadDeadlines();
});

function loadNotes() {
    fetch('http://localhost:8081/api/notes')
        .then(response => response.json())
        .then(notes => {
            const notesList = document.getElementById('notes-list');
            notesList.innerHTML = '';
            notes.forEach(note => {
                const noteElement = createNoteElement(note);
                notesList.appendChild(noteElement);
            });
        })
        .catch(error => console.error('Error loading notes:', error));
}

function createNoteElement(note) {
    const div = document.createElement('div');
    div.className = 'item';
    
    const titleDiv = document.createElement('div');
    titleDiv.className = 'item-title';
    titleDiv.textContent = note.title;
    
    const contentDiv = document.createElement('div');
    contentDiv.className = 'item-content';
    contentDiv.textContent = note.content;
    
    const deleteBtn = document.createElement('button');
    deleteBtn.className = 'delete-btn';
    deleteBtn.textContent = 'Удалить';
    deleteBtn.onclick = function() { deleteNote(note.id); };
    
    div.appendChild(titleDiv);
    div.appendChild(contentDiv);
    div.appendChild(deleteBtn);
    
    return div;
}

function addNote() {
    const titleInput = document.getElementById('note-title');
    const contentInput = document.getElementById('note-content');
    
    const title = titleInput.value.trim();
    const content = contentInput.value.trim();
    
    if (!title || !content) {
        alert('Заполните заголовок и текст заметки');
        return;
    }
    
    fetch('http://localhost:8081/api/notes', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify({ title: title, content: content })
    })
    .then(response => response.json())
    .then(() => {
        titleInput.value = '';
        contentInput.value = '';
        loadNotes();
    })
    .catch(error => console.error('Error adding note:', error));
}

function deleteNote(id) {
    fetch('http://localhost:8081/api/notes/' + id, {
        method: 'DELETE'
    })
    .then(() => loadNotes())
    .catch(error => console.error('Error deleting note:', error));
}

function loadDeadlines() {
    fetch('http://localhost:8082/api/deadlines')
        .then(response => response.json())
        .then(deadlines => {
            const deadlinesList = document.getElementById('deadlines-list');
            deadlinesList.innerHTML = '';
            deadlines.forEach(deadline => {
                const deadlineElement = createDeadlineElement(deadline);
                deadlinesList.appendChild(deadlineElement);
            });
        })
        .catch(error => console.error('Error loading deadlines:', error));
}

function createDeadlineElement(deadline) {
    const div = document.createElement('div');
    div.className = 'item';
    
    const titleDiv = document.createElement('div');
    titleDiv.className = 'item-title';
    titleDiv.textContent = deadline.taskName;
    
    const dateDiv = document.createElement('div');
    dateDiv.className = 'item-date';
    dateDiv.textContent = 'Срок: ' + formatDate(deadline.dueDate);
    
    const deleteBtn = document.createElement('button');
    deleteBtn.className = 'delete-btn';
    deleteBtn.textContent = 'Удалить';
    deleteBtn.onclick = function() { deleteDeadline(deadline.id); };
    
    div.appendChild(titleDiv);
    div.appendChild(dateDiv);
    div.appendChild(deleteBtn);
    
    return div;
}

function formatDate(dateString) {
    const date = new Date(dateString);
    const day = String(date.getDate()).padStart(2, '0');
    const month = String(date.getMonth() + 1).padStart(2, '0');
    const year = date.getFullYear();
    return day + '.' + month + '.' + year;
}

function addDeadline() {
    const taskNameInput = document.getElementById('deadline-task-name');
    const dueDateInput = document.getElementById('deadline-due-date');
    
    const taskName = taskNameInput.value.trim();
    const dueDate = dueDateInput.value;
    
    if (!taskName || !dueDate) {
        alert('Заполните название задачи и дату');
        return;
    }
    
    fetch('http://localhost:8082/api/deadlines', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify({ taskName: taskName, dueDate: dueDate })
    })
    .then(response => response.json())
    .then(() => {
        taskNameInput.value = '';
        dueDateInput.value = '';
        loadDeadlines();
    })
    .catch(error => console.error('Error adding deadline:', error));
}

function deleteDeadline(id) {
    fetch('http://localhost:8082/api/deadlines/' + id, {
        method: 'DELETE'
    })
    .then(() => loadDeadlines())
    .catch(error => console.error('Error deleting deadline:', error));
}
