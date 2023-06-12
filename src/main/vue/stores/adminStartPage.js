import {defineStore} from 'pinia'

import {ref} from 'vue'

import api from '../api'
import axios from "axios";

export const useAdminStartPageStore = defineStore('adminStartPage', () => {
    const todos = ref([])
    let selectedTodo = ref(null)
    let showTodos = ref(false)

    function addTodo(todo) {
        const newId = todos.value.length + 1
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

    function printTodos() {
        axios.get('/api/todos')
            .then(response => {
                console.log(response.data);
            })
            .catch(error => {
                console.error(error);
            });
    }

    // sort to-do list

    function sortTodos() {

        // TODO sort for time/date

    }

    function processTodos() {

        for(let i = 0; i < todos.value.length; i++) {
            if(todos.value[i].type === 'UnlockUser')
            {
                loadUserData(todos.value[i].username).then(res =>{
                    todos.value[i]['description'] = generateUnlockUserTodoDescription(res)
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
        todoListActive,
        getTodoById,
        todoClickedHandler,
        sortTodos,
        testTodoItem: "todoItem",
        printTodos,
        requestUnlockUser
    }


})
