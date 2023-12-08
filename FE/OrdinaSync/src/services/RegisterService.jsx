import axios from 'axios';

const BASE_URL = 'http://localhost:8080';

const RegisterService = {
  postRegister: async (data) => {
    try {
      const response = await axios.post(`${BASE_URL}/auth/register`, data);
      return response;
    } catch (error) {
      // Handle error if needed
      console.error("An error occurred during registering:", error);
      throw error;
    }
  },
};

export default RegisterService;