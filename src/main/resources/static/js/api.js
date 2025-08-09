/**
 * 
 */
const API_BASE_URL = "https://frequent-edi-mechiar-340bc362.koyeb.app/";

function fetchData() {
  fetch(`${API_BASE_URL}/api/your-endpoint`)
    .then(response => {
      if (!response.ok) {
        throw new Error(`HTTP error! status: ${response.status}`);
      }
      return response.json();
    })
    .then(data => {
      console.log("APIからのデータ:", data);
      // ここに画面表示などの処理を追加可能
    })
    .catch(error => {
      console.error("API呼び出しエラー:", error);
    });
}

// ページ読み込み時に実行
window.addEventListener("DOMContentLoaded", () => {
  fetchData();
});
