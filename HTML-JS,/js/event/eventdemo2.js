    const netflixBtn = document.getElementById("netflixBtn");
    const changeBtn = document.getElementById("changeBtn");
    const linkDisplay = document.getElementById("linkDisplay");

    netflixBtn.addEventListener("click", () => {
      window.open("https://www.netflix.com", "_blank");
    });

    changeBtn.addEventListener("click", () => {
      linkDisplay.innerHTML = 'Current Link: <a href="https://www.wikipedia.org" target="_blank">Wikipedia</a>';
    });
  