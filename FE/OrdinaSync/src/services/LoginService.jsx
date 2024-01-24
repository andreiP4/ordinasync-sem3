  import axios from 'axios';

const BASE_URL = 'http://localhost:8080';

const   LoginService = {
  postLogin: async (data) => {
    try {
      const response = await axios.post(`${BASE_URL}/auth/login`, data);
      
      if (response.status === 200) {
        sessionStorage.setItem("accessToken", response.data.accessToken);
      }

      return response;
    } catch (error) {
      // Handle error if needed
      console.error("An error occurred during login:", error);
      throw error;
    }
  },
};

export default LoginService;