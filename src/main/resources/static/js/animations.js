(() => {
  document.documentElement.classList.add('js-enabled');

  const runWhenReady = (callback) => {
    if (document.readyState === 'loading') {
      document.addEventListener('DOMContentLoaded', callback, { once: true });
      return;
    }
    callback();
  };

  runWhenReady(() => {
    const prefersReducedMotion = window.matchMedia('(prefers-reduced-motion: reduce)').matches;
    const revealElements = Array.from(document.querySelectorAll('[data-reveal]'));

    if (prefersReducedMotion) {
      document.documentElement.classList.add('reduced-motion');
      revealElements.forEach((element) => element.classList.add('is-visible'));
      return;
    }

    if ('IntersectionObserver' in window) {
      const revealObserver = new IntersectionObserver((entries, observer) => {
        entries.forEach((entry) => {
          if (!entry.isIntersecting) {
            return;
          }

          entry.target.classList.add('is-visible');
          observer.unobserve(entry.target);
        });
      }, {
        root: null,
        rootMargin: '0px 0px -70px 0px',
        threshold: 0.12
      });

      revealElements.forEach((element, index) => {
        element.style.transitionDelay = `${Math.min((index % 6) * 85, 425)}ms`;
        revealObserver.observe(element);
      });
    } else {
      revealElements.forEach((element) => element.classList.add('is-visible'));
    }

    document.querySelectorAll('[data-spotlight]').forEach((card) => {
      card.addEventListener('pointermove', (event) => {
        const rect = card.getBoundingClientRect();
        card.style.setProperty('--mouse-x', `${event.clientX - rect.left}px`);
        card.style.setProperty('--mouse-y', `${event.clientY - rect.top}px`);
      });

      card.addEventListener('pointerleave', () => {
        card.style.removeProperty('--mouse-x');
        card.style.removeProperty('--mouse-y');
      });
    });
  });
})();
