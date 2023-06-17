import axios from 'axios';

export default {
    list() {
        return axios.get('/api/allGroups/');
    },
    listInBuilding(id) {
        return axios.get('/api/buildings/'+ id+'/groups');
    },
    get(id) {
        return axios.get('/api/groups/' + id);
    },
    save(name,buildingID) {
       let groupCmd = {
           name: name,
           buildingID: buildingID
       };
        return axios.post('/api/newGroup', groupCmd);
    },
    update(group, indices) {
        return axios.put('/api/groups/' + group, indices)
    },
    getAllRoomsInBuilding(id){
         return axios.get('/api/roomsInBuilding/'+ id)
    }
}