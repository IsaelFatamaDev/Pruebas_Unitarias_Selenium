const api = 'http://localhost:8080/api/users';

async function fetchUsers() {
     const res = await fetch(api);
     const users = await res.json();
     const tbody = document.querySelector('#usersTable tbody');
     tbody.innerHTML = '';
     users.forEach(u => {
          const tr = document.createElement('tr');
          tr.innerHTML = `<td>${u.id}</td><td>${u.firstName}</td><td>${u.lastName}</td><td>${u.email}</td><td>${u.role}</td><td>${u.status}</td>`;
          tbody.appendChild(tr);
     });
}

document.getElementById('userForm').addEventListener('submit', async (e) => {
     e.preventDefault();
     const user = {
          firstName: document.getElementById('firstName').value,
          lastName: document.getElementById('lastName').value,
          email: document.getElementById('email').value,
          role: document.getElementById('role').value,
          status: document.getElementById('status').value
     };
     await fetch(api, { method: 'POST', headers: { 'Content-Type': 'application/json' }, body: JSON.stringify(user) });
     e.target.reset();
     setTimeout(fetchUsers, 300);
});

fetchUsers();
