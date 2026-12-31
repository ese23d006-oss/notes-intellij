import { getNotes, createNote, deleteNote } from './api.js';
import { renderNotes } from './ui.js';

const $ = id => document.getElementById(id);

async function load() {
    try {
        const notes = await getNotes($('search').value);
        renderNotes($('list'), notes, remove);
    } catch {
        alert('Жагсаалтыг ачаалж чадсангүй.');
    }
}

async function remove(id) {
    if (!confirm('Устгах уу?')) return;
    try {
        await deleteNote(id);
    } catch {
        alert('Устгаж чадсангүй.');
        return;
    }
    await load();
}

$('form').onsubmit = async e => {
    e.preventDefault();
    try {
        await createNote({ title: $('title').value, content: $('content').value });
    } catch {
        alert('Хадгалж чадсангүй. Гарчгаа оруулна уу.');
        return;
    }
    $('form').reset();
    await load();
};

$('search').oninput = load;
await load();