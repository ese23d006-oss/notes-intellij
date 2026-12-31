const BASE = '/api/notes';

async function request(url, options) {
    const res = await fetch(url, options);
    if (!res.ok) throw new Error(`Алдаа: ${res.status}`);
    return res;
}

export async function getNotes(query) {
    const url = query ? `${BASE}/search?title=${encodeURIComponent(query)}` : BASE;
    return (await request(url)).json();
}

export function createNote(note) {
    return request(BASE, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(note)
    });
}

export function deleteNote(id) {
    return request(`${BASE}/${id}`, { method: 'DELETE' });
}