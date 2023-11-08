import axios from 'axios';

const BASE_URL = 'http://localhost:8080';

const SearchUserService = {
  getUsers: () => {
    return axios.get(`${BASE_URL}/users/`);
  },
};

export default SearchUserService;