import {defineStore} from "pinia";
import {ref} from "vue";
import api from "@/main/vue/api";


export const useDesignStore = defineStore('corporateDesign', () => {
    const design = ref([])

    function requestDesigns() {
        return new Promise((resolve, reject) => {
            api.corporateDesign.list().then(res => {
                design.value = res.data
                resolve()

                /*if (design.value.length > 0) {
                    console.log(design.value[0].companyName)
                    console.log(design.value[0].street)
                    console.log(design.value[0].city)
                    console.log(design.value[0].foregroundColor)
                }*/
            }).catch(() => {
                design.value = []
                reject()
            })
        })
    }

    function updateImpressum(design) {
        return new Promise((resolve, reject) => {
            api.corporateDesign.updateImpressum(design)
                .then(res => {
                    // Promise wird resolved, wenn die Aktualisierung erfolgreich ist
                    resolve(res.data);
                })
                .catch(error => {
                    // Fehler bei der Benutzeraktualisierung
                    reject(error);
                });
        });
    }

    function updateColors(design) {
        return new Promise((resolve, reject) => {
            api.corporateDesign.updateColors(design)
                .then(res => {
                    // Promise wird resolved, wenn die Aktualisierung erfolgreich ist
                    resolve(res.data);
                })
                .catch(error => {
                    // Fehler bei der Benutzeraktualisierung
                    reject(error);
                });
        });
    }

    function updateName(design) {
        return new Promise((resolve, reject) => {
            api.corporateDesign.updateName(design)
                .then(res => {
                    // Promise wird resolved, wenn die Aktualisierung erfolgreich ist
                    resolve(res.data);
                })
                .catch(error => {
                    // Fehler bei der Aktualisierung der Namen
                    reject(error);
                });
        });
    }

    function updateLogo(design) {
        return new Promise((resolve, reject) => {
            api.corporateDesign.updateLogo(design)
                .then(res => {
                    // Promise wird resolved, wenn die Aktualisierung erfolgreich ist
                    resolve(res.data);
                })
                .catch(error => {
                    // Fehler bei der Aktualisierung des Logos
                    reject(error);
                });
        });
    }


    return { design, requestDesigns, updateImpressum, updateColors, updateName, updateLogo}
})