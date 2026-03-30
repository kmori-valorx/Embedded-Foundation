package com.valorx.framework.base;

import com.codeborne.selenide.SelenideElement;
import com.valorx.framework.utils.FrameUtils;

/**
 * Opt-in contract for Page Objects that live inside an iframe.
 *
 * <p>A page that implements this interface declares <em>which</em> iframe
 * element it belongs to, and the default {@link #switchToIframe()} / 
 * {@link #switchToDefaultContent()} methods handle the <em>how</em> via
 * {@link FrameUtils} – so no page ever hard-codes WebDriver frame-switching
 * logic directly.
 *
 * <h3>Usage pattern</h3>
 * <pre>{@code
 *   public class FieldsPage implements Loadable<FieldsPage>, IframeHandler<FieldsPage> {
 *
 *       \@Override
 *       public SelenideElement getIframeElement() {
 *           return $(".valorxwaveGridWizardComponent iframe");
 *       }
 *
 *       public FieldsPage clickAddFields() {
 *           switchToIframe();         // handled by the interface default
 *           addFieldsButton.click();
 *           return this;
 *       }
 *   }
 * }</pre>
 *
 * @param <T> the concrete Page type for fluent chaining
 */
public interface IframeHandler<T> {

    /**
     * Returns the {@code <iframe>} (or custom element wrapping the iframe)
     * that this page lives inside.
     *
     * <p>Implementations must not return {@code null}.
     */
    SelenideElement getIframeElement();

    /**
     * Switches WebDriver focus into this page's iframe.
     * Delegates to {@link FrameUtils#switchToFrame(SelenideElement)}.
     *
     * @return {@code this} page for method chaining
     */
    @SuppressWarnings("unchecked")
    default T switchToIframe() {
        FrameUtils.switchToFrame(getIframeElement());
        return (T) this;
    }

    /**
     * Returns WebDriver focus to the top-level document (exits all frames).
     * Delegates to {@link FrameUtils#switchToDefaultContent()}.
     */
    default void switchToDefaultContent() {
        FrameUtils.switchToDefaultContent();
    }
}
