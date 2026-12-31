function element(tag, text, className = '') {
    const el = document.createElement(tag);
    el.textContent = text;
    el.className = className;
    return el;
}

export function renderNotes(list, notes, onDelete) {
    list.replaceChildren(...notes.map(note => {
        const li = element('li', '', 'card');
        const button = element('button', 'Устгах', 'btn btn-danger');
        button.onclick = () => onDelete(note.id);
        li.append(element('b', note.title), element('p', note.content), button);
        return li;
    }));
}