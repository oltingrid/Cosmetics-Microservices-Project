import { useState } from 'react';
import { useAdministratorVM } from '../viewmodel/useAdministratorVM';
import './AdministratorPage.css';
import type { UtilizatorDTO } from '../model/UtilizatorDTO';
import Logout from './Logout';

export default function AdministratorPage() {
  const {
    users, loading, error,
    filterRole, setFilterRole,
    saveUser, updateUser, deleteUser, exportUsers
  } = useAdministratorVM();

  const [newUser, setNewUser] = useState<UtilizatorDTO>({
  id_utilizator: 0,
  nume: '',
  prenume: '',
  email: '',
  parola: '',
  rol: '',
});


  const filteredUsers = users.filter(u =>
    filterRole === '' || u.rol.toLowerCase() === filterRole.toLowerCase()
  );

const handleSave = () => {
  if (newUser.id_utilizator && newUser.id_utilizator !== 0) {
    // existing user → update
    updateUser(newUser.id_utilizator, newUser);
  } else {
    // new user → add
    saveUser(newUser);
  }
  setNewUser({
    id_utilizator: 0,
    nume: '',
    prenume: '',
    email: '',
    parola: '',
    rol: ''
  });
};


  return (
    <div className="admin-page">
      <h2>Administrator Panel</h2>
      <Logout />

      {loading && <p>Loading...</p>}
      {error && <p className="error">{error}</p>}

      <div className="filter-bar">
        <input
          type="text"
          placeholder="Filter by Role"
          value={filterRole}
          onChange={e => setFilterRole(e.target.value)}
        />
      </div>

      <table>
        <thead>
          <tr>
            <th>First Name</th>
            <th>Last Name</th>
            <th>Email (Username)</th>
            <th>Role</th>
            <th>Actions</th>
            </tr>

        </thead>
       <tbody>
        {filteredUsers.map((u: UtilizatorDTO) => (
            <tr key={u.id_utilizator}>
                <td>{u.nume}</td>
                <td>{u.prenume}</td>
                <td>{u.email}</td>
                <td>{u.rol}</td>
                <td>
                <button onClick={() => setNewUser({
                id_utilizator: u.id_utilizator,
                nume: u.nume,
                prenume: u.prenume,
                email: u.email,
                parola: u.parola,
                rol: u.rol
                })}>
                    Edit
                </button>
                <button onClick={() => deleteUser(u.id_utilizator)}>Delete</button>
                </td>
            </tr>
        ))}
        </tbody>

      </table>

     <h3>{newUser.id_utilizator ? 'Edit User' : 'Add New User'}</h3>

        <input
        placeholder="First Name"
        value={newUser.nume}
        onChange={e => setNewUser({ ...newUser, nume: e.target.value })}
        />

        <input
        placeholder="Last Name"
        value={newUser.prenume}
        onChange={e => setNewUser({ ...newUser, prenume: e.target.value })}
        />

        <input
        placeholder="Email"
        value={newUser.email}
        onChange={e => setNewUser({ ...newUser, email: e.target.value })}
        />

        <input
        placeholder="Password"
        value={newUser.parola}
        onChange={e => setNewUser({ ...newUser, parola: e.target.value })}
        />

        <input
        placeholder="Role"
        value={newUser.rol}
        onChange={e => setNewUser({ ...newUser, rol: e.target.value })}
        />

      <button onClick={handleSave}>Save</button>

      <h3>Export Users</h3>
      <button onClick={exportUsers}>CSV</button>
    </div>
  );
}
