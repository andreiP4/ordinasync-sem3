import axios from 'axios';

const BASE_URL = 'http://localhost:8080';

const LoginService = {
  postLogin: (data) => {
    response = axios.post(`${BASE_URL}/auth/login`, data);
    if(response.data.status === 200){
      localStorage.setItem("accessToken", response.data.token);
    }

    return response;
  },
};

export default LoginService;