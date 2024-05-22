document.addEventListener('DOMContentLoaded', () => {
    const awardsListElement = document.getElementById('awards-list');
    const awardDetailsElement = document.getElementById('award-details');
    const addAwardForm = document.getElementById('add-award-form');
  
    // Load the list of awards
    if (awardsListElement) {
      loadAwardsList();
    }
  
    // Load award details if on details page
    if (awardDetailsElement) {
      const urlParams = new URLSearchParams(window.location.search);
      const awardId = urlParams.get('awardId');
      if (awardId) {
        loadAwardDetails(awardId);
      }
    }
  
    // Handle add award form submission
    if (addAwardForm) {
      addAwardForm.addEventListener('submit', event => {
        event.preventDefault();
        const formData = new FormData(addAwardForm);
        const awardData = Object.fromEntries(formData);
        addAward(awardData);
      });
    }
  
    function loadAwardsList() {
      fetch('http://localhost:8080/MovieDatabaseApp/add-award')
        .then(response => response.json())
        .then(data => {
          awardsListElement.innerHTML = '';
          data.forEach(award => {
            const awardCard = document.createElement('div');
            awardCard.className = 'award-card';
            awardCard.innerHTML = `
              <h3>${award.category}</h3>
              <p>Winner: ${award.winnerName}</p>
              <p>Year: ${award.year}</p>
              <button onclick="deleteAward(${award.awardId})">Delete</button>
              <a href="award-details.html?awardId=${award.awardId}">View Details</a>
            `;
            awardsListElement.appendChild(awardCard);
          });
        })
        .catch(error => console.error('Error fetching awards:', error));
    }
  
    function loadAwardDetails(awardId) {
      fetch('http://localhost:8080/MovieDatabaseApp/award-details')
        .then(response => response.json())
        .then(data => {
          awardDetailsElement.innerHTML = `
            <h2>${data.category}</h2>
            <p>Winner: ${data.winnerName}</p>
            <p>Year: ${data.year}</p>
            <p>Genre: ${data.genre}</p>
            <p>Movie ID: ${data.movieId}</p>
            <p>Person ID: ${data.personId}</p>
          `;
        })
        .catch(error => console.error('Error fetching award details:', error));
    }
  
    function addAward(awardData) {
      fetch('http://localhost:8080/wa2324-webedge/add-award', {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json'
        },
        body: JSON.stringify(awardData)
      })
      .then(response => response.json())
      .then(data => {
        if (data.success) {
          window.location.href = 'index.html';
        } else {
          alert('Error adding award: ' + data.message);
        }
      })
      .catch(error => console.error('Error adding award:', error));
    }
  
    window.deleteAward = function(awardId) {
      fetch('http://localhost:8080/MovieDatabaseApp/award-delete', {
        method: 'DELETE'
      })
      .then(response => response.json())
      .then(data => {
        if (data.success) {
          loadAwardsList();
        } else {
          alert('Error deleting award: ' + data.message);
        }
      })
      .catch(error => console.error('Error deleting award:', error));
    };

    // script.js
    document.addEventListener('DOMContentLoaded', () => {
    const navToggle = document.querySelector('.nav-toggle');
    const navLinks = document.querySelector('.nav-links');

    navToggle.addEventListener('click', () => {
        navLinks.classList.toggle('expanded');
    });
});
});
