# Todo app (Room, add / edit / delete)

## Likhne ka order
1. Todo.kt            @Entity data class
2. TodoDao.kt         getAll (Flow), insert, update, delete
3. TodoDatabase.kt    @Database, DAO deta hai
4. TodoViewModel.kt   collect + add / edit / toggle / delete
5. TodoScreen.kt      UI, editingId se Add/Update
6. di/AppModule + MainActivity -> RUN
7. Test (fake DAO)

## Yaad rakho
- getAll() Flow deta hai, to reload karne ki zaroorat nahi
- Edit: todo.copy(...) + dao.update, id same rehti hai
- insert/update/delete suspend hain, viewModelScope se call karo

## Follow ups
- Filter All/Done: screen mein `todos.filter { it.done }`
- Naya column: database version badhao + Migration
- Badi app: Repository layer DAO ke upar
