
const deleteBtn = document.querySelector('#delete-btn');
const editBtn = document.querySelector('#edit-btn');

if(deleteBtn){
    deleteBtn.addEventListener('click', (e) => {
        const id = document.querySelector('#article-id').value;
        e.preventDefault();
        // backend server에 delete 요청을 보낸다.
        fetch(`/api/articles/${id}`,{
            method: 'DELETE',
        }).then((res) => {
                alert('삭제가 완료되었습니다.');
                location.replace('/articles');
        })
    })
}
const modifyButton = document.getElementById('modify-btn');
if (modifyButton) {
    modifyButton.addEventListener('click', event => {
        let params = new URLSearchParams(location.search);
        let id = params.get('id');

        fetch(`/api/articles/${id}`, {
            method: 'PUT',
            headers: {
                "Content-Type": "application/json",
            },
            body: JSON.stringify({
                title: document.getElementById('title').value,
                content: document.getElementById('content').value
            })
        })
            .then(() => {
                alert('수정이 완료되었습니다.');
                location.replace(`/articles/${id}`);
            });
    });
}