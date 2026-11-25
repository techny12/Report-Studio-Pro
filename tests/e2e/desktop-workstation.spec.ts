import { test, expect } from '@playwright/test';

test.describe('Desktop Workstation Features', () => {
  test.beforeEach(async ({ page }) => {
    await page.goto('/report_studio_desktop.html', { waitUntil: 'domcontentloaded' });
    const skipBtn = page.locator('#skip-splash-btn');
    try {
      if (await skipBtn.isVisible({ timeout: 1500 })) {
        await skipBtn.click({ force: true, timeout: 2000 });
      }
    } catch (e) {}
    // Give brief moment for splash transition
    await page.waitForTimeout(600);
  });

  test('loads desktop dashboard and displays custom forms section', async ({ page }) => {
    await expect(page.locator('#app-header')).toBeVisible();
    await expect(page.locator('#header-title')).toContainText('Custom Report');
    await expect(page.locator('#mode-custom-form')).toBeVisible();
    await expect(page.locator('#tab-forms')).toBeVisible();
  });

  test('switches tabs between Your Forms and Report History', async ({ page }) => {
    const tabHistory = page.locator('#tab-history');
    await tabHistory.click();
    await expect(page.locator('#section-history')).toBeVisible();
    await expect(page.locator('#section-forms')).toBeHidden();

    const tabForms = page.locator('#tab-forms');
    await tabForms.click();
    await expect(page.locator('#section-forms')).toBeVisible();
  });

  test('navigates to Form Builder when clicking create button', async ({ page }) => {
    const createBtn = page.locator('#btn-web-primary-create');
    await createBtn.click();
    await expect(page.locator('#builder-view')).toBeVisible();
    await expect(page.locator('#builder-form-name')).toBeVisible();

    // Cancel back to dashboard
    await page.locator('#btn-cancel-builder').click();
    await expect(page.locator('#dashboard-view')).toBeVisible();
  });

  test('interacts with navigation modes', async ({ page }) => {
    await page.locator('#web-nav-studio').click();
    await expect(page.locator('#mode-custom-report')).toBeVisible();

    await page.locator('#web-nav-forms').click();
    await expect(page.locator('#mode-custom-form')).toBeVisible();
  });
});
