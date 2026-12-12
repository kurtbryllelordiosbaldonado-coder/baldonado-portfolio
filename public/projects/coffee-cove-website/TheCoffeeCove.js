function filter(cat, btn) {
  document.querySelectorAll('.dash-tab').forEach(t => t.classList.remove('active'));
  btn.classList.add('active');

  const cards = document.querySelectorAll('.dash-card');
  let delay = 0;
  cards.forEach(card => {
    if (cat === 'all' || card.dataset.cat === cat) {
      card.style.display = 'flex';
      card.style.animation = 'none';
      card.offsetHeight;
      card.style.animation = `fadeUp 0.4s ease ${delay}s forwards`;
      delay += 0.06;
    } else {
      card.style.display = 'none';
    }
  });
}
