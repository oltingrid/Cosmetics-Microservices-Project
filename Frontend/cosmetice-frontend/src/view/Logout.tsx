import { useNavigate } from 'react-router-dom';
import './Logout.css';

export default function Logout() {
  const navigate = useNavigate();

  const handleLogout = () => {
    localStorage.removeItem('token');
    localStorage.removeItem('role');
    navigate('/');
  };

  return (
     <button className="logout-button" onClick={handleLogout}>
      Logout
    </button>
  );
}
