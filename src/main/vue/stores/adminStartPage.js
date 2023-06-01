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





    // handle click on todo card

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
        showTodoList,
        closeTodoList,
        todoListActive,
        getTodoById,
        todoClickedHandler,
        sortTodos,
        testTodoItem: "todoItem",
        printTodos
    }


})
