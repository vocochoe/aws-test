const articleId = document.getElementById("article-id").value;

// 댓글 등록
const createBtn = document.getElementById("comment-create-btn");

if (createBtn) {
    createBtn.addEventListener("click", () => {
        const body = document.getElementById("comment-body").value;

        if (!body.trim()) {
            alert("댓글 내용을 입력해주세요!");

            return;
        }

        fetch(`/api/articles/${articleId}/comments`, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({ body: body })
        })
            .then(response => {
                if (response.ok) {
                    alert("댓글이 등록되었습니다.");

                    location.reload();
                } else {
                    alert("댓글 등록 실패");
                }
            });
    });
}

// 댓글 수정 버튼 클릭
document.querySelectorAll(".comment-edit-btn").forEach(btn => {
    btn.addEventListener("click", () => {
        const cardBody = btn.closest(".card-body");
        const pTag = cardBody.querySelector(".comment-body");
        const textarea = cardBody.querySelector(".comment-edit-textarea");
        const saveBtn = cardBody.querySelector(".comment-save-btn");
        const cancelBtn = cardBody.querySelector(".comment-cancel-btn");


        pTag.classList.add("d-none");
        textarea.classList.remove("d-none");
        btn.classList.add("d-none");
        saveBtn.classList.remove("d-none");
        cancelBtn.classList.remove("d-none");
    });
});

// 댓글 수정
document.querySelectorAll(".comment-save-btn").forEach(btn => {
    btn.addEventListener("click", () => {
        const commentId = btn.getAttribute("data-id");
        const cardBody = btn.closest(".card-body");
        const textarea = cardBody.querySelector(".comment-edit-textarea");
        const newBody = textarea.value.trim();

        fetch(`/api/comments/${commentId}`, {
            method: "PUT",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({ body: newBody })
        })
            .then(response => {
                if (response.ok) {
                    alert("댓글이 수정되었습니다.");
                    location.reload();
                } else {
                    alert("댓글 수정 오류");
                }
            });
    });
});

// 댓글 수정 취소
document.querySelectorAll(".comment-cancel-btn").forEach(btn => {
    btn.addEventListener("click", () => {
        const cardBody = btn.closest(".card-body");
        const pTag = cardBody.querySelector(".comment-body");
        const textarea = cardBody.querySelector(".comment-edit-textarea");
        const editBtn = cardBody.querySelector(".comment-edit-btn");
        const saveBtn = cardBody.querySelector(".comment-save-btn");
        const cancelBtn = cardBody.querySelector(".comment-cancel-btn");

        textarea.classList.add("d-none");
        saveBtn.classList.add("d-none");
        cancelBtn.classList.add("d-none");

        // 원래 댓글 표시
        pTag.classList.remove("d-none");
        editBtn.classList.remove("d-none");
    });
});


// 댓글 삭제
document.querySelectorAll(".comment-delete-btn").forEach(btn => {
    btn.addEventListener("click", () => {
        const commentId = btn.getAttribute("data-id");

        if (confirm("정말 이 댓글을 삭제하시겠습니까?")) {
            fetch(`/api/comments/${commentId}`, {
                method: "DELETE"
            })
                .then(response => {
                    if (response.ok) {
                        alert("댓글이 삭제되었습니다.");

                        location.reload();
                    } else {
                        alert("댓글 삭제 실패");
                    }
                });
        }
    });
});