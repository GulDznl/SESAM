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

                if (design.value.length > 0) {
                    console.log(design.value[0].companyName)
                    console.log(design.value[0].street)
                    console.log(design.value[0].city)
                    console.log(design.value[0].foregroundColor)
                }
            }).catch(() => {
                design.value = []
                reject()
            })
        })
    }


    return { design, requestDesigns }
})