import { getNotes, createNote, deleteNote } from './api.js';
import { renderNotes } from './ui.js';

const $ = id => document.getElementById(id);

async function load() {
    const notes = await getNotes($('search').value);
    renderNotes($('list'), notes, remove);
}

async function remove(id) {
    if (!confirm('Устгах уу?')) return;
    await deleteNote(id);
    load();
}

$('form').onsubmit = async e => {
    e.preventDefault();
    try {
        await createNote({ title: $('title').value, content: $('content').value });
        $('form').reset();
        load();
    } catch {
        alert('Хадгалж чадсангүй. Гарчгаа оруулна уу.');
    }
};

$('search').oninput = load;
load();