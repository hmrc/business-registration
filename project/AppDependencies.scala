/*
 * Copyright 2026 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

import play.sbt.PlayImport.ws
import sbt.*

object AppDependencies {

  private val playVersion      = "-play-30"
  private val bootstrap        = "10.10.0"
  private val hmrcMongoVersion = "2.15.0"

  val compile: Seq[ModuleID] = Seq(
    "uk.gov.hmrc.mongo" %% s"hmrc-mongo$playVersion"        % hmrcMongoVersion,
    "uk.gov.hmrc"       %% s"bootstrap-backend$playVersion" % bootstrap,
    ws
  )

  val test: Seq[ModuleID] = Seq(
    "uk.gov.hmrc"       %% s"bootstrap-test$playVersion"  % bootstrap,
    "uk.gov.hmrc.mongo" %% s"hmrc-mongo-test$playVersion" % hmrcMongoVersion
  ).map(_ % Test)

  val overrides: Seq[ModuleID] = Seq(
    "com.rabbitmq"        % "amqp-client"   % "5.38.0", // CVE-2026-106122/CVE-2026-106121/XRAY-1167491
  )

  def apply(): Seq[ModuleID] = compile ++ test ++ overrides

}
