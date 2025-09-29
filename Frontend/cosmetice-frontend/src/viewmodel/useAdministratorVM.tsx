import { useState, useEffect } from 'react';
import axios from 'axios';

export function useAdministratorVM() {
  const [users, setUsers] = useState<any[]>([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');
  const [filterRole, setFilterRole] = useState('');
  
  const loadUsers = () => {
    setLoading(true);
    axios.get('http://localhost:8082/utilizatori')
      .then(res => {
        setUsers(res.data as any[]);
        setLoading(false);
      })
      .catch(() => {
        setError('Failed to load users.');
        setLoading(false);
      });
  };

  useEffect(() => {
    loadUsers();
  }, []);

  const saveUser = (user: any) =>
    axios.post('http://localhost:8082/utilizatori', user).then(loadUsers);

  const deleteUser = (id: number) =>
    axios.delete(`http://localhost:8082/utilizatori/${id}`).then(loadUsers);

  const updateUser = (id: number, user: any) =>
    axios.put(`http://localhost:8082/utilizatori/${id}`, user).then(loadUsers);

  const exportUsers = () => {
  window.open(`http://localhost:8082/utilizatori/export/csv`, '_blank');
};

  return {
    users,
    loading,
    error,
    filterRole,
    setFilterRole,
    saveUser,
    deleteUser,
    updateUser,
    exportUsers,
    loadUsers
  };
}
