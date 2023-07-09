import {defineStore} from 'pinia'

import {ref} from 'vue'

import api from '../api'
import axios from "axios";
import {useCredentialStore} from "./credentials";

export const useAdminStartPageStore = defineStore('adminStartPage', () => {
    const todos = ref([])
    let selectedTodo = ref(null)
    let showTodos = ref(false)

    let credentialStore = useCredentialStore()

    function addTodo(todo) {
        todos.value.push(
            todo
        )
    }



    function requestTodos() {
        return new Promise((resolve, reject) => {
            api.todo.list().then(res => {
                todos.value = res.data

                processTodos()
                sortTodos()

                resolve()
            }).catch(() => {
                todos.value = []
                reject()
            })
        })
    }



    function showTodoList() {
        showTodos.value = true
    }
    function closeTodoList() {
        showTodos.value = false
    }

    function todoListActive() {
        return showTodos.value
    }

    // sort to-do list

    function sortTodos() {

        // TODO sort for time/date

    }

    // deletes to do from database
    function deleteTodo(id) {
        return new Promise((resolve, reject) => {
            api.todo.delete(id).then(res => {


                resolve()
            }).catch(() => {
                reject()
            })
        })

    }

    function getNumberOfTodos() {
        return todos.value.length
    }

    function processTodos() {

        for(let i = 0; i < todos.value.length; i++) {
            if(todos.value[i].type === 'UnlockUser')
            {
                loadUserData(todos.value[i].username).then(res =>{
                    todos.value[i]['description'] = generateUnlockUserTodoDescription(res)
                })

            }
            if(todos.value[i].type === 'IssuerRequest')
            {

                loadUserData(todos.value[i].username).then(userData =>{
                    credentialStore.requestCredentials().then(r => {
                        let requestedCredentialString = credentialStore.getCredentialById(todos.value[i].credentialId).name
                        let desc = userData.firstname + " " +userData.lastname + " " + userData.email + " - Angefragtes Credential: " + requestedCredentialString

                        todos.value[i]['description'] = desc
                        console.log(desc)
                    })


                    })




            }


        }


    }

    // load user data from API
    async function loadUserData(username) {

        try{
            const res = await axios.get('/api/users/'+username)
            return res.data
        }
        catch (e) {

        }

    }

    // unlock user
    function requestUnlockUser(user) {
        return new Promise((resolve, reject) => {
            api.users.unlock(user).then(res => {
                user = res.data
                resolve()
            }).catch(() => {
                reject()
            })
        })
    }

    // reject user
    function rejectUser(user) {
        return new Promise((resolve, reject) => {
            api.users.reject(user).then(res => {
                user = res.data
                resolve()
            }).catch(() => {
                reject()
            })
        })
    }

    // accept credential issuer request
    function acceptIssuerRequest(user,credentialId) {
        return new Promise((resolve, reject) => {
            api.users.acceptIssuerRequest(user,credentialId).then(res => {
                user = res.data
                resolve()
            }).catch(() => {
                reject()
            })
        })
    }
    // reject credential issuer request
    function rejectIssuerRequest(user,credentialId) {
        return new Promise((resolve, reject) => {
            api.users.rejectIssuerRequest(user,credentialId).then(res => {
                user = res.data
                resolve()
            }).catch(() => {
                reject()
            })
        })
    }

    // generate a description for an unlockUser to-do item
    function generateUnlockUserTodoDescription(userData) {
        let requestedRolesString = ""
        if(userData.issuer) {
            requestedRolesString = requestedRolesString + " " + "Herausgeber"
        }
        if(userData.editor) {
            requestedRolesString = requestedRolesString + ", " + "Bearbeiter"
        }
        if(userData.admin) {
            requestedRolesString = requestedRolesString + ", " + "Administrator"
        }
        if(! (userData.issuer || userData.admin || userData.editor)) {
            requestedRolesString = " keine"
        }

        return userData.firstname + " " +userData.lastname + " " + userData.email + " - Angefragte Rollen: " + requestedRolesString
    }








    // handle click on to-do card

    function todoClickedHandler(id) {
        selectedTodo.value = getTodoById(id)

    }

// returns the todo with given id, returns null if not found

    function getTodoById(id) {


        let todoWithId = todos.value.find((td) => td.id == id)
        if(todoWithId == undefined) {

            return null
        }
        else {

            return todoWithId

        }
    }



    return {
        todos,
        addTodo,
        requestTodos,
        selectedTodo,
        processTodos,
        showTodoList,
        closeTodoList,
        rejectUser,
        deleteTodo,
        todoListActive,
        getNumberOfTodos,
        getTodoById,
        todoClickedHandler,
        acceptIssuerRequest,
        rejectIssuerRequest,
        sortTodos,
        requestUnlockUser
    }


})
