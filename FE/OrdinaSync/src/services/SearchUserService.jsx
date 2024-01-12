import axios from 'axios';

const BASE_URL = 'http://localhost:8080';

const SearchUserService = {
  getAll: async (token) => {
    try {
      const response = await axios.get(`${BASE_URL}/users/all`, {
        headers : {
          'Authorization': `Bearer ${token}`
        }
      });

      return response;
    } catch (error) {
      console.error("An error occurred:", error);
      throw error;
    }
  },
  getAllUsers: async (token) => {
    try {
      const response = await axios.get(`${BASE_URL}/users`, {
        headers : {
          'Authorization': `Bearer ${token}`
        }
      });

      return response;
    } catch (error) {
      console.error("An error occurred:", error);
      throw error;
    }
  }
};

export default SearchUserService;