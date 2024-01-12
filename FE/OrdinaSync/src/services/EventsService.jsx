import axios from 'axios';

const BASE_URL = 'http://localhost:8080';

const EventsService = {
    getCorporateEvents: async (token, date1, date2)=>{
        try {
            const response = await axios.get(`${BASE_URL}/events`, {
              headers : {
                'Authorization': `Bearer ${token}`
              },
              params: {
                startTime : date1,
                endTime : date2
              }
            });
            return response;
        }catch (error) {
            console.error("An error occurred:", error);
            throw error;
        } 
    },

    postEvent: async (eventData, token) =>{
      try{
        const response = await axios.post(`${BASE_URL}/events/create`, eventData, {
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

export default EventsService;