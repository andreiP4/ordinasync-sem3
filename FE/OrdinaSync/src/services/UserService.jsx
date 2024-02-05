import axios from 'axios';
import { decodeToken } from 'react-jwt';
const BASE_URL = 'http://localhost:8080/users';

const UserService = {
  getUserDetails: async (accessToken) => {
    try {
        const accessToken = sessionStorage.getItem('accessToken');
        let decodedToken;
        if (accessToken) {
            decodedToken = decodeToken(accessToken);
        }
      const response = await axios.get(`${BASE_URL}/userDetails/${decodedToken.userId}`, {
        headers: {
          Authorization: `Bearer ${accessToken}`,
        },
      });
      return response.data;
    } catch (error) {
      console.error('Error fetching user details:', error);
      throw error;
    }
  },

  updateUserDetails: async (updateData, accessToken) => {
    console.log(updateData);
    try {
      const response = await axios.put(`${BASE_URL}`, updateData, {
        headers: {
          Authorization: `Bearer ${accessToken}`,
        },
      });
      return response.status === 200;
    } catch (error) {
      console.error('Error updating user details:', error);
      throw error;
    }
  },
};

export default UserService;
