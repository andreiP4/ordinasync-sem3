import axios from "axios";

const BASE_URL = "http://localhost:8080";

const InvitationService = {
    createInvitation: async (token, data) => {
        try {
            const response = await axios.post(`${BASE_URL}/invitations/create`, data, {
                headers: {
                    'Authorization': `Bearer ${token}`
                }
            });
            return response;
        } catch (error) {
      // Handle error if needed
        console.error("An error occurred during creating an invitation:", error);
        throw error;
        }
    },

    updateInvitation: async (token, data) => {
        try {
            const response = await axios.put(`${BASE_URL}/invitations/update`, data, {
                headers: {
                    'Authorization': `Bearer ${token}`
                }
            });
            return response;
        } catch (error) {
      // Handle error if needed
        console.error("An error occurred during updating an invitation:", error);
        throw error;
        }
    },

    getInvitations: async (token) => {
        try {
            const response = await axios.get(`${BASE_URL}/invitations/received`, {
                headers: {
                    'Authorization': `Bearer ${token}`
                }
            });
            return response;
        } catch (error) {
      // Handle error if needed
        console.error("An error occurred during creating an invitation:", error);
        throw error;
        }
    },

    getSentInvitations: async (token) => {
        try {
            const response = await axios.get(`${BASE_URL}/invitations/sent`, {
                headers: {
                    'Authorization': `Bearer ${token}`
                }
            });
            return response;
        } catch (error) {
      // Handle error if needed
        console.error("An error occurred during creating an invitation:", error);
        throw error;
        }
    },
};

export default InvitationService;