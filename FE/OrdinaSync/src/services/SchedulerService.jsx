import axios from 'axios';

const BASE_URL = 'http://localhost:8080';

const SchedulerService = {
    getSchedule: async (token) =>{
        try {
            const response = await axios.get(`${BASE_URL}/schedule`, {
              headers : {
                'Authorization': `Bearer ${token}`
              }
            });
            return response;
        }catch (error) {
            console.error("An error occurred:", error);
            throw error;
        }      
    },

    postSchedule: async (data, token) =>{
        try{
          const response = await axios.post(`${BASE_URL}/schedule/create`, data, {
            headers : {
              'Authorization': `Bearer ${token}`
            }
          });
          return response;
        } catch (error){
          console.error("An error occurred:", error);
          throw error;
        }
    }
}

export default SchedulerService