import {
    Navigate,
    Outlet,
  } from 'react-router-dom';
  import { decodeToken } from 'react-jwt';

const ProtectedRoute = ({
    isAllowed
  }) => {
    const accessToken = sessionStorage.getItem('accessToken');
    let decodedToken;
    if (accessToken) {
        decodedToken = decodeToken(accessToken);
    }
    if (!accessToken || !isAllowed.includes(decodedToken.roles[0]))
    {
    if (!accessToken) {
        return <Navigate to="/"/>;
    }
    else if (decodedToken.roles[0] === "ADMIN") {
        return <Navigate to="/admin" replace/>;
    }
    else {
        return <Navigate to={`/schedule/${decodedToken.sub}`} />;
    }
    }
    return <Outlet />;
  };

export default ProtectedRoute;