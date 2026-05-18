#!/usr/bin/env node
import * as cdk from 'aws-cdk-lib/core';
import { NfolioStack } from '../lib/nfolio-stack';

const app = new cdk.App();
new NfolioStack(app, 'NfolioStack', {
  // env: { account: process.env.CDK_DEFAULT_ACCOUNT, region: process.env.CDK_DEFAULT_REGION },
});
