(function () {
    function updatePhotoPreview() {
        const photoUrl = document.getElementById('photoUrl').value.trim();
        const preview = document.getElementById('photoPreview');
        const empty = document.getElementById('photoPreviewEmpty');
        if (!photoUrl) {
            preview.classList.add('is-hidden');
            preview.removeAttribute('src');
            empty.classList.remove('is-hidden');
            return;
        }
        preview.src = photoUrl;
        preview.classList.remove('is-hidden');
        empty.classList.add('is-hidden');
    }

    document.getElementById('photoUrl').addEventListener('input', updatePhotoPreview);

    document.getElementById('petForm').addEventListener('submit', async function (event) {
        event.preventDefault();
        const photoUrl = document.getElementById('photoUrl').value.trim();
        const body = {
            name: document.getElementById('name').value.trim(),
            species: document.getElementById('species').value.trim(),
            breed: document.getElementById('breed').value.trim(),
            age: parseInt(document.getElementById('age').value, 10),
            gender: document.getElementById('gender').value,
            location: document.getElementById('location').value.trim(),
            status: document.getElementById('status').value,
            photos: photoUrl ? [photoUrl] : []
        };
        try {
            const response = await fetch('/api/pets', {
                method: 'POST',
                credentials: 'include',
                headers: csrfHeaders({ 'Content-Type': 'application/json' }),
                body: JSON.stringify(body)
            });
            if (response.status === 401 || response.status === 403) {
                window.location.href = '/login';
                return;
            }
            if (!response.ok) {
                const err = await response.text();
                document.getElementById('errorPet').textContent = 'Error: ' + err;
                return;
            }
            window.location.href = '/pets';
        } catch (error) {
            document.getElementById('errorPet').textContent = 'Error al registrar mascota.';
        }
    });
})();
