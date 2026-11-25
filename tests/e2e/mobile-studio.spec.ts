import { test, expect } from '@playwright/test';

test.describe('Mobile Touch Studio Features', () => {
  test.beforeEach(async ({ page }) => {
    await page.goto('/report_studio_mobile.html', { waitUntil: 'domcontentloaded' });
    const skipBtn = page.locator('#skip-splash-btn');
    if (await skipBtn.isVisible({ timeout: 2000 }).catch(() => false)) {
      await skipBtn.click();
    }
    await page.waitForTimeout(600);
  });

  test('loads mobile studio with touch dashboard and navigation', async ({ page }) => {
    await expect(page.locator('#app')).toBeVisible();
    await expect(page.locator('#dashboard-view')).toBeVisible();
    await expect(page.locator('#nav-custom-form')).toBeVisible();
    await expect(page.locator('#nav-custom-report')).toBeVisible();
  });

  test('toggles between Custom Form and Report Studio views', async ({ page }) => {
    const reportNav = page.locator('#nav-custom-report');
    await reportNav.click();
    await expect(page.locator('#mode-custom-report')).toBeVisible();
    await expect(page.locator('#mode-custom-form')).toBeHidden();

    const formNav = page.locator('#nav-custom-form');
    await formNav.click();
    await expect(page.locator('#mode-custom-form')).toBeVisible();
  });

  test('opens new form builder on mobile', async ({ page }) => {
    const fabBtn = page.locator('#fab-create-form');
    await fabBtn.click();
    await expect(page.locator('#builder-view')).toBeVisible();
    await expect(page.locator('#builder-form-name')).toBeVisible();

    // Click back to return
    await page.locator('#header-back-btn').click();
    await expect(page.locator('#dashboard-view')).toBeVisible();
  });
});
