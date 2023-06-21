import axios from "axios";

export async function getUserRoles() {
    let username = await loadUsername()
    let roles = await loadUserRoles(username)
    return roles
}

async function loadUsername() {
    try {
        const res = await axios.get('/api/getUsername');
        return res.data;
    } catch (error) {
        console.error(error);
        throw error;
    }
}

async function loadUserRoles(username) {
        try {
            const res = await axios.get('api/users/' + username);
            const isAdmin = res.data.admin;
            const isIssuer = res.data.issuer;
            const isEditor = res.data.editor;
            let roles = {isAdmin: isAdmin,isIssuer: isIssuer,isEditor: isEditor}
            console.log(roles)
            return roles
        } catch (error) {
            console.error(error);
            throw error;
    }
    
}

