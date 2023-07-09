import axios from 'axios';

export default {
    // Macht GET-Aufruf auf /api/design und gibt das Ergebnis zurück.
    list() {
        return axios.get('/api/design');
    },
    // Macht GET-Aufruf auf /api/design/${companyName} und gibt das Ergebnis zurück.
    get(companyName) {
        return axios.get('/api/design/${companyName}');
    },
    // Macht PUT-Aufruf auf /api/design/updateImpressum und gibt das Ergebnis zurück.
    updateImpressum(design) {
        let designCmd = {companyName : design.companyName,
                        street : design.street,
                        city : design.city,
                        streetNumber : design.streetNumber,
                        postCode : design.postCode,
                        phoneNumber : design.phoneNumber,
                        email : design.email}

        console.log('street: ',  design.street);

        return axios.put('/api/design/updateImpressum', designCmd);
    },
    // Macht PUT-Aufruf auf /api/design/updateColors und gibt das Ergebnis zurück.
    updateColors(design) {
        let designCmd = {companyName : design.companyName,
                        backgroundColor : design.backgroundColor,
                        foregroundColor : design.foregroundColor,
                        fontColor : design.fontColor}

        console.log('updateColors backgroundColorr: ',  design.backgroundColor);
        console.log('updateColors foregroundColorr: ',  design.foregroundColor);
        console.log('updateColors fontColorr: ',  design.fontColor);

        return axios.put('/api/design/updateColors', designCmd);
    },
    // Macht PUT-Aufruf auf /api/design/updateName und gibt das Ergebnis zurück.
    updateName(design) {
        let designCmd = {companyName : design.companyName,
                        websiteName: design.websiteName}

        console.log('updateName websiteName: ',  designCmd.websiteName);

        return axios.put('/api/design/updateName', designCmd);
    },
    // Macht PUT-Aufruf auf /api/design/updateLogo und gibt das Ergebnis zurück.
    updateLogo(design) {
        let designCmd = {companyName : design.companyName,
                        logo: design.logo}

        console.log('updateName logo: ',  designCmd.logo);

        return axios.put('/api/design/updateLogo', designCmd);
    }
}