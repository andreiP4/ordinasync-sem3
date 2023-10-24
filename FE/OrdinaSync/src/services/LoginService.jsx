import axios from 'axios';

const BASE_URL = 'http://localhost:8080';

const LoginService = {
  postLogin: (data) => {
    return axios.post(`${BASE_URL}/users/login`, data);
  },
};

export default LoginService;