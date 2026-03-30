package com.valorx.framework.base;

/**
 * Contract that every Page Object must fulfil.
 *
 * <p>{@code T} is the concrete Page type so callers can chain fluently:
 * <pre>{@code
 *   gridDetailsPage.waitUntilLoaded()
 *                  .selectDataSource("Account")
 *                  .clickNext();
 * }</pre>
 */
public interface Loadable<T> {

    /**
     * Blocks until the page / component's root element is visible and
     * interactive.  Implementations should use Selenide conditions rather
     * than hard sleeps.
     *
     * @return {@code this} page for method chaining
     */
    T waitUntilLoaded();

    /**
     * Asserts that this page / component is no longer visible –
     * typically used after dismissing a modal, picker, or overlay.
     *
     * <p>Implementations must override this method and call
     * {@code rootElement.shouldNotBe(Condition.visible)} (or equivalent).
     */
    default void shouldNotBeVisible() {
        throw new UnsupportedOperationException(
            "shouldNotBeVisible() is not implemented for this page / component");
    }
}
